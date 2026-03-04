package com.example.cryptotrading.service;

import com.example.cryptotrading.client.BinanceClient;
import com.example.cryptotrading.client.HuobiClient;
import com.example.cryptotrading.client.dto.MarketQuote;
import com.example.cryptotrading.common.SupportedSymbol;
import com.example.cryptotrading.entity.AggregatedPrice;
import com.example.cryptotrading.repository.AggregatedPriceRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

@Service
public class PriceAggregationService {

    private final BinanceClient binanceClient;
    private final HuobiClient huobiClient;
    private final AggregatedPriceRepository priceRepository;

    public PriceAggregationService(BinanceClient binanceClient,
                                   HuobiClient huobiClient,
                                   AggregatedPriceRepository priceRepository) {
        this.binanceClient = binanceClient;
        this.huobiClient = huobiClient;
        this.priceRepository = priceRepository;
    }

    public void aggregateAndSaveBestPrices() {
        List<MarketQuote> quotes = new ArrayList<>();
        quotes.addAll(safeFetch(binanceClient::fetchQuotes));
        quotes.addAll(safeFetch(huobiClient::fetchQuotes));

        if (quotes.isEmpty()) return;

        Map<String, List<MarketQuote>> bySymbol = new HashMap<>();
        for (MarketQuote q : quotes) {
            bySymbol.computeIfAbsent(q.symbol(), k -> new ArrayList<>()).add(q);
        }

        Instant now = Instant.now();

        for (SupportedSymbol sym : SupportedSymbol.values()) {
            List<MarketQuote> symQuotes = bySymbol.getOrDefault(sym.symbol(), List.of());
            if (symQuotes.isEmpty()) continue;

            BigDecimal bestBid = symQuotes.stream().map(MarketQuote::bid).max(Comparator.naturalOrder()).orElse(null);
            BigDecimal bestAsk = symQuotes.stream().map(MarketQuote::ask).min(Comparator.naturalOrder()).orElse(null);

            if (bestBid == null || bestAsk == null) continue;

            priceRepository.save(new AggregatedPrice(sym.symbol(), bestBid, bestAsk, now));
        }
    }

    private List<MarketQuote> safeFetch(SupplierWithException<List<MarketQuote>> supplier) {
        try {
            return supplier.get();
        } catch (Exception e) {
            return List.of();
        }
    }

    @FunctionalInterface
    interface SupplierWithException<T> {
        T get() throws Exception;
    }
}
