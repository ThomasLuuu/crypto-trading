package com.example.cryptotrading.scheduler;

import com.example.cryptotrading.service.PriceAggregationService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class PriceAggregationScheduler {

    private final PriceAggregationService service;

    public PriceAggregationScheduler(PriceAggregationService service) {
        this.service = service;
    }

    @Scheduled(fixedRateString = "${app.pricing.schedulerMs:10000}")
    public void run() {
        service.aggregateAndSaveBestPrices();
    }
}
