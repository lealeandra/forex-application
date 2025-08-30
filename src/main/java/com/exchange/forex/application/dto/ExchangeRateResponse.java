package com.exchange.forex.application.dto;

public class ExchangeRateResponse {
    private String from;
    private String to;
    private double rate;

    public ExchangeRateResponse(String from, String to, double rate) {
        this.from = from;
        this.to = to;
        this.rate = rate;
    }

    // Getters and Setters
}