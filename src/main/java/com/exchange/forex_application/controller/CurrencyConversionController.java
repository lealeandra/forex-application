package com.exchange.forex_application.controller;

import java.math.BigDecimal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CurrencyConversionController {

    private final CurrencyConversionService conversionService = null;

    @GetMapping("/convert")
    public ResponseEntity<Object> convertCurrency(
            @RequestParam BigDecimal amount,
            @RequestParam String from,
            @RequestParam String to) {

        Object response = conversionService.convert(amount, from, to);
        return ResponseEntity.ok(response);
    }
}