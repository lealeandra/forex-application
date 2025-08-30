package com.exchange.forex_application.service;

import com.exchange.forex_application.response.ConversionResponse;
import java.math.BigDecimal;

public interface CurrencyConversionService {
    ConversionResponse convert(BigDecimal amount, String fromCurrency, String toCurrency);
}