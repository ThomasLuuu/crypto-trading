package com.example.cryptotrading.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "aggregated_price", indexes = {
        @Index(name = "idx_price_symbol_ts", columnList = "symbol, timestamp")
})
public class AggregatedPrice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String symbol; // BTCUSDT/ETHUSDT

    @Column(nullable = false, precision = 38, scale = 18)
    private BigDecimal bestBid;

    @Column(nullable = false, precision = 38, scale = 18)
    private BigDecimal bestAsk;

    @Column(nullable = false)
    private Instant timestamp;

    public AggregatedPrice() {}

    public AggregatedPrice(String symbol, BigDecimal bestBid, BigDecimal bestAsk, Instant timestamp) {
        this.symbol = symbol;
        this.bestBid = bestBid;
        this.bestAsk = bestAsk;
        this.timestamp = timestamp;
    }

    public Long getId() { return id; }
    public String getSymbol() { return symbol; }
    public BigDecimal getBestBid() { return bestBid; }
    public BigDecimal getBestAsk() { return bestAsk; }
    public Instant getTimestamp() { return timestamp; }

    public void setId(Long id) { this.id = id; }
    public void setSymbol(String symbol) { this.symbol = symbol; }
    public void setBestBid(BigDecimal bestBid) { this.bestBid = bestBid; }
    public void setBestAsk(BigDecimal bestAsk) { this.bestAsk = bestAsk; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
