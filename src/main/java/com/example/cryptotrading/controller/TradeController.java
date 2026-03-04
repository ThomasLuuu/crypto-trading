package com.example.cryptotrading.controller;

import com.example.cryptotrading.common.SupportedSymbol;
import com.example.cryptotrading.dto.TradeRequest;
import com.example.cryptotrading.dto.TradeResponse;
import com.example.cryptotrading.entity.TradeTransaction;
import com.example.cryptotrading.exception.UnsupportedSymbolException;
import com.example.cryptotrading.repository.TradeTransactionRepository;
import com.example.cryptotrading.service.TradeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    private final TradeService tradeService;
    private final TradeTransactionRepository tradeRepo;

    public TradeController(TradeService tradeService, TradeTransactionRepository tradeRepo) {
        this.tradeService = tradeService;
        this.tradeRepo = tradeRepo;
    }

    @PostMapping
    public TradeResponse trade(@Valid @RequestBody TradeRequest req) {
        SupportedSymbol sym;
        try {
            sym = SupportedSymbol.from(req.getSymbol());
        } catch (Exception e) {
            throw new UnsupportedSymbolException(e.getMessage());
        }

        TradeTransaction tx = tradeService.trade(sym, req.getSide(), req.getQuantity());
        return new TradeResponse(tx.getId(), tx.getSymbol(), tx.getSide(), tx.getPrice(), tx.getQuantity(), tx.getTotal(), tx.getTimestamp());
    }

    @GetMapping
    public List<TradeResponse> history() {
        return tradeRepo.findAllByOrderByTimestampDesc().stream()
                .map(tx -> new TradeResponse(tx.getId(), tx.getSymbol(), tx.getSide(), tx.getPrice(), tx.getQuantity(), tx.getTotal(), tx.getTimestamp()))
                .toList();
    }
}
