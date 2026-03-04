package com.example.cryptotrading.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class HuobiTickersResponse {
    private List<Tick> data;

    public List<Tick> getData() { return data; }
    public void setData(List<Tick> data) { this.data = data; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Tick {
        private String symbol; // e.g. btcusdt
        private java.math.BigDecimal bid;
        private java.math.BigDecimal ask;

        public String getSymbol() { return symbol; }
        public java.math.BigDecimal getBid() { return bid; }
        public java.math.BigDecimal getAsk() { return ask; }

        public void setSymbol(String symbol) { this.symbol = symbol; }
        public void setBid(java.math.BigDecimal bid) { this.bid = bid; }
        public void setAsk(java.math.BigDecimal ask) { this.ask = ask; }
    }
}
