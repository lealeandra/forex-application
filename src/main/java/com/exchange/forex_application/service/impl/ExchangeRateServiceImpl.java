package com.exchange.forex_application.service.impl;

import com.exchange.forex_application.dto.ExchangeRateResponse;
import com.exchange.forex_application.repository.ConversionRepository;
import com.exchange.forex_application.service.ExchangeRateService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor 
public class ExchangeRateServiceImpl implements ExchangeRateService {
	public ExchangeRateResponse getExchangeRate1(String fromCurrency, String toCurrency) {
		return null;}
	


    private final ConversionRepository conversionRepository = null;

    @Value("${exchange-rate.api.key}")
    private String apiKey;

    @Value("${exchange-rate.api.base-url}")
    private String apiBaseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public ExchangeRateResponse getExchangeRate(String fromCurrency, String toCurrency) {
    
        String url = String.format("%s/live?access_key=%s&source=%s&currencies=%s",
                apiBaseUrl, apiKey, fromCurrency, toCurrency);

  
     
        ExchangeRateResponse mockResponse = new ExchangeRateResponse();
        mockResponse.setSuccess(true);
        mockResponse.setSource("USD");
  
        return mockResponse;
    }

  
}