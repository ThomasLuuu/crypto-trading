package com.example.cryptotrading.repository;

import com.example.cryptotrading.entity.WalletBalance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WalletBalanceRepository extends JpaRepository<WalletBalance, Long> {
    Optional<WalletBalance> findByCurrency(String currency);
}
