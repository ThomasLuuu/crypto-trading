package com.example.cryptotrading.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class BinanceBookTickerItem {
    private String symbol;
    private String bidPrice;
    private String askPrice;

    public String getSymbol() { return symbol; }
    public String getBidPrice() { return bidPrice; }
    public String getAskPrice() { return askPrice; }

    public void setSymbol(String symbol) { this.symbol = symbol; }
    public void setBidPrice(String bidPrice) { this.bidPrice = bidPrice; }
    public void setAskPrice(String askPrice) { this.askPrice = askPrice; }
}
