package com.example.cryptotrading.exception;

public class PriceNotAvailableException extends RuntimeException {
    public PriceNotAvailableException(String message) { super(message); }
}
