package com.exchange.forex_application.controller;

import com.exchange.forex_application.dto.ExchangeRateResponse;
import com.exchange.forex_application.service.ExchangeRateService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/exchange-rates")
public class ExchangeRateController {

    private final ExchangeRateService exchangeRateService;

    public ExchangeRateController(ExchangeRateService exchangeRateService) {
        this.exchangeRateService = exchangeRateService;
    }

    @GetMapping
    public ExchangeRateResponse getExchangeRate(
            @RequestParam String from,
            @RequestParam String to) {
        return exchangeRateService.getExchangeRate(from, to);
    }
}