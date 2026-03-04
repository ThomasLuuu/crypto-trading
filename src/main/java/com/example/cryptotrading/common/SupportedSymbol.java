package com.example.cryptotrading.common;

import java.util.Locale;

public enum SupportedSymbol {
    BTCUSDT("BTCUSDT", "BTC"),
    ETHUSDT("ETHUSDT", "ETH");

    private final String symbol;
    private final String baseCurrency;

    SupportedSymbol(String symbol, String baseCurrency) {
        this.symbol = symbol;
        this.baseCurrency = baseCurrency;
    }

    public String symbol() {
        return symbol;
    }

    public String baseCurrency() {
        return baseCurrency;
    }

    public static SupportedSymbol from(String raw) {
        if (raw == null) throw new IllegalArgumentException("symbol is required");
        String v = raw.trim().toUpperCase(Locale.ROOT);
        for (SupportedSymbol s : values()) {
            if (s.symbol.equals(v)) return s;
        }
        throw new IllegalArgumentException("Unsupported symbol: " + raw);
    }
}
