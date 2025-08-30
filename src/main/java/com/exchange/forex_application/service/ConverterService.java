package com.exchange.forex_application.service;

import java.math.BigDecimal;

public interface ConverterService {
    ConversionResponse convert(BigDecimal amount, String fromCurrency, String toCurrency);
}