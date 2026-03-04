package com.example.cryptotrading.dto;

import com.example.cryptotrading.common.TradeSide;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class TradeRequest {

    @NotBlank
    private String symbol;

    @NotNull
    private TradeSide side;

    @NotNull
    @DecimalMin(value = "0.00000001", inclusive = true)
    private BigDecimal quantity;

    public String getSymbol() { return symbol; }
    public TradeSide getSide() { return side; }
    public BigDecimal getQuantity() { return quantity; }

    public void setSymbol(String symbol) { this.symbol = symbol; }
    public void setSide(TradeSide side) { this.side = side; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }
}
