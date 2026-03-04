package com.example.cryptotrading.controller;

import com.example.cryptotrading.dto.WalletResponse;
import com.example.cryptotrading.service.WalletService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @GetMapping
    public WalletResponse wallet() {
        Map<String, java.math.BigDecimal> map = walletService.getAllBalances().stream()
                .collect(Collectors.toMap(
                        b -> b.getCurrency(),
                        b -> b.getBalance()
                ));
        return new WalletResponse(map);
    }
}
