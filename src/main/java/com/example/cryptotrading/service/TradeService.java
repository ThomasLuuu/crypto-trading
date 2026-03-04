package com.example.cryptotrading.service;

import com.example.cryptotrading.common.SupportedSymbol;
import com.example.cryptotrading.common.TradeSide;
import com.example.cryptotrading.entity.AggregatedPrice;
import com.example.cryptotrading.entity.TradeTransaction;
import com.example.cryptotrading.entity.WalletBalance;
import com.example.cryptotrading.exception.InsufficientBalanceException;
import com.example.cryptotrading.repository.TradeTransactionRepository;
import com.example.cryptotrading.repository.WalletBalanceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;

@Service
public class TradeService {

    private final PriceService priceService;
    private final WalletBalanceRepository walletRepo;
    private final TradeTransactionRepository tradeRepo;

    public TradeService(PriceService priceService,
                        WalletBalanceRepository walletRepo,
                        TradeTransactionRepository tradeRepo) {
        this.priceService = priceService;
        this.walletRepo = walletRepo;
        this.tradeRepo = tradeRepo;
    }

    @Transactional
    public TradeTransaction trade(SupportedSymbol symbol, TradeSide side, BigDecimal quantity) {
        if (quantity == null || quantity.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("quantity must be > 0");
        }

        AggregatedPrice latest = priceService.getLatest(symbol);

        BigDecimal price = (side == TradeSide.BUY) ? latest.getBestAsk() : latest.getBestBid();
        BigDecimal total = price.multiply(quantity).setScale(18, RoundingMode.HALF_UP);

        WalletBalance usdt = walletRepo.findByCurrency("USDT")
                .orElseThrow(() -> new IllegalStateException("USDT wallet not initialized"));

        WalletBalance coin = walletRepo.findByCurrency(symbol.baseCurrency())
                .orElseGet(() -> walletRepo.save(new WalletBalance(symbol.baseCurrency(), BigDecimal.ZERO)));

        if (side == TradeSide.BUY) {
            if (usdt.getBalance().compareTo(total) < 0) {
                throw new InsufficientBalanceException("Insufficient USDT. Need " + total + ", have " + usdt.getBalance());
            }
            usdt.setBalance(usdt.getBalance().subtract(total));
            coin.setBalance(coin.getBalance().add(quantity));
        } else {
            if (coin.getBalance().compareTo(quantity) < 0) {
                throw new InsufficientBalanceException("Insufficient " + coin.getCurrency() + ". Need " + quantity + ", have " + coin.getBalance());
            }
            coin.setBalance(coin.getBalance().subtract(quantity));
            usdt.setBalance(usdt.getBalance().add(total));
        }

        walletRepo.save(usdt);
        walletRepo.save(coin);

        TradeTransaction tx = new TradeTransaction(
                symbol.symbol(),
                side.name(),
                price,
                quantity,
                total,
                Instant.now()
        );
        return tradeRepo.save(tx);
    }
}
