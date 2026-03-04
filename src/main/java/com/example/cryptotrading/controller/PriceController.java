package com.example.cryptotrading.controller;

import com.example.cryptotrading.common.SupportedSymbol;
import com.example.cryptotrading.dto.PriceResponse;
import com.example.cryptotrading.entity.AggregatedPrice;
import com.example.cryptotrading.exception.UnsupportedSymbolException;
import com.example.cryptotrading.service.PriceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prices")
public class PriceController {

    private final PriceService priceService;

    public PriceController(PriceService priceService) {
        this.priceService = priceService;
    }

    @GetMapping("/{symbol}")
    public PriceResponse latest(@PathVariable String symbol) {
        SupportedSymbol sym;
        try {
            sym = SupportedSymbol.from(symbol);
        } catch (Exception e) {
            throw new UnsupportedSymbolException(e.getMessage());
        }

        AggregatedPrice p = priceService.getLatest(sym);
        return new PriceResponse(p.getSymbol(), p.getBestBid(), p.getBestAsk(), p.getTimestamp());
    }
}
