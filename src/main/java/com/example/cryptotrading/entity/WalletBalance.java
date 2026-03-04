package com.example.cryptotrading.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "wallet_balance", uniqueConstraints = {
        @UniqueConstraint(name = "uk_wallet_currency", columnNames = "currency")
})
public class WalletBalance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String currency; // USDT/BTC/ETH

    @Column(nullable = false, precision = 38, scale = 18)
    private BigDecimal balance;

    public WalletBalance() {}

    public WalletBalance(String currency, BigDecimal balance) {
        this.currency = currency;
        this.balance = balance;
    }

    public Long getId() { return id; }
    public String getCurrency() { return currency; }
    public BigDecimal getBalance() { return balance; }

    public void setId(Long id) { this.id = id; }
    public void setCurrency(String currency) { this.currency = currency; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
}
