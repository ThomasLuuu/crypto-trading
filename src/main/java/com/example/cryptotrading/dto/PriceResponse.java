package com.example.cryptotrading.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record PriceResponse(
        String symbol,
        BigDecimal bestBid,
        BigDecimal bestAsk,
        Instant timestamp
) {}
