package com.example.cryptotrading.dto;

import java.math.BigDecimal;
import java.util.Map;

public record WalletResponse(Map<String, BigDecimal> balances) {}
