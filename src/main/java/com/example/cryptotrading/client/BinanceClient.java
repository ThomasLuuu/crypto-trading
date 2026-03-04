package com.example.cryptotrading.client;

import com.example.cryptotrading.client.dto.BinanceBookTickerItem;
import com.example.cryptotrading.client.dto.MarketQuote;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;

@Component
public class BinanceClient {

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://api.binance.com")
            .build();

    public List<MarketQuote> fetchQuotes() {
        BinanceBookTickerItem[] items = webClient.get()
                .uri("/api/v3/ticker/bookTicker")
                .retrieve()
                .bodyToMono(BinanceBookTickerItem[].class)
                .block();

        if (items == null) return List.of();

        Instant now = Instant.now();
        return Arrays.stream(items)
                .filter(i -> i.getSymbol() != null)
                .filter(i -> i.getSymbol().equalsIgnoreCase("BTCUSDT") || i.getSymbol().equalsIgnoreCase("ETHUSDT"))
                .map(i -> new MarketQuote(
                        "BINANCE",
                        i.getSymbol().toUpperCase(),
                        new BigDecimal(i.getBidPrice()),
                        new BigDecimal(i.getAskPrice()),
                        now
                ))
                .toList();
    }
}
