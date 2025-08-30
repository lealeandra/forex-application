package service;

import com.exchange.forex.application.dto.ExchangeRateResponse;

public interface ExchangeRateService {
    ExchangeRateResponse getExchangeRate(String fromCurrency, String toCurrency);
} 