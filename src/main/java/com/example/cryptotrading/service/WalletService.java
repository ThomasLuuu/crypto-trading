package com.example.cryptotrading.service;

import com.example.cryptotrading.entity.WalletBalance;
import com.example.cryptotrading.repository.WalletBalanceRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class WalletService {

    private final WalletBalanceRepository walletRepo;

    public WalletService(WalletBalanceRepository walletRepo) {
        this.walletRepo = walletRepo;
    }

    public List<WalletBalance> getAllBalances() {
        return walletRepo.findAll();
    }

    public WalletBalance getOrCreate(String currency) {
        return walletRepo.findByCurrency(currency)
                .orElseGet(() -> walletRepo.save(new WalletBalance(currency, BigDecimal.ZERO)));
    }
}
