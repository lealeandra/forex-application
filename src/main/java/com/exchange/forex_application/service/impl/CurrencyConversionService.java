package com.exchange.forex_application.service.impl;

import java.math.BigDecimal;

import org.springframework.web.reactive.function.client.ClientResponse;

public interface CurrencyConversionService {

	ClientResponse convert(BigDecimal amount, String fromCurrency, String toCurrency);

	void main(String[] args);

}
