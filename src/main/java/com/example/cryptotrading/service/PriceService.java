package com.example.cryptotrading.service;

import com.example.cryptotrading.common.SupportedSymbol;
import com.example.cryptotrading.entity.AggregatedPrice;
import com.example.cryptotrading.exception.PriceNotAvailableException;
import com.example.cryptotrading.repository.AggregatedPriceRepository;
import org.springframework.stereotype.Service;

@Service
public class PriceService {

    private final AggregatedPriceRepository priceRepository;

    public PriceService(AggregatedPriceRepository priceRepository) {
        this.priceRepository = priceRepository;
    }

    public AggregatedPrice getLatest(SupportedSymbol symbol) {
        return priceRepository.findTopBySymbolOrderByTimestampDesc(symbol.symbol())
                .orElseThrow(() -> new PriceNotAvailableException("No aggregated price yet for " + symbol.symbol()));
    }
}
