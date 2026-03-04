package com.example.cryptotrading.client.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record MarketQuote(
        String exchange,
        String symbol,
        BigDecimal bid,
        BigDecimal ask,
        Instant timestamp
) {}
