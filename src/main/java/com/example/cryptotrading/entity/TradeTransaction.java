package com.example.cryptotrading.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "trade_transaction", indexes = {
        @Index(name = "idx_trade_ts", columnList = "timestamp")
})
public class TradeTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String symbol;

    @Column(nullable = false)
    private String side; // BUY/SELL

    @Column(nullable = false, precision = 38, scale = 18)
    private BigDecimal price;

    @Column(nullable = false, precision = 38, scale = 18)
    private BigDecimal quantity;

    @Column(nullable = false, precision = 38, scale = 18)
    private BigDecimal total; // price * quantity

    @Column(nullable = false)
    private Instant timestamp;

    public TradeTransaction() {}

    public TradeTransaction(String symbol, String side, BigDecimal price, BigDecimal quantity, BigDecimal total, Instant timestamp) {
        this.symbol = symbol;
        this.side = side;
        this.price = price;
        this.quantity = quantity;
        this.total = total;
        this.timestamp = timestamp;
    }

    public Long getId() { return id; }
    public String getSymbol() { return symbol; }
    public String getSide() { return side; }
    public BigDecimal getPrice() { return price; }
    public BigDecimal getQuantity() { return quantity; }
    public BigDecimal getTotal() { return total; }
    public Instant getTimestamp() { return timestamp; }

    public void setId(Long id) { this.id = id; }
    public void setSymbol(String symbol) { this.symbol = symbol; }
    public void setSide(String side) { this.side = side; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }
    public void setTotal(BigDecimal total) { this.total = total; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
