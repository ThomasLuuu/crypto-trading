package com.example.cryptotrading.client;

import com.example.cryptotrading.client.dto.HuobiTickersResponse;
import com.example.cryptotrading.client.dto.MarketQuote;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Instant;
import java.util.List;
import java.util.Locale;

@Component
public class HuobiClient {

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://api.huobi.pro")
            .build();

    public List<MarketQuote> fetchQuotes() {
        HuobiTickersResponse resp = webClient.get()
                .uri("/market/tickers")
                .retrieve()
                .bodyToMono(HuobiTickersResponse.class)
                .block();

        if (resp == null || resp.getData() == null) return List.of();

        Instant now = Instant.now();
        return resp.getData().stream()
                .filter(t -> t.getSymbol() != null)
                .filter(t -> {
                    String s = t.getSymbol().toLowerCase(Locale.ROOT);
                    return s.equals("btcusdt") || s.equals("ethusdt");
                })
                .map(t -> new MarketQuote(
                        "HUOBI",
                        t.getSymbol().toUpperCase(Locale.ROOT),
                        t.getBid(),
                        t.getAsk(),
                        now
                ))
                .toList();
    }
}
