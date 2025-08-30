package com.exchange.forex_application.service.impl;

import com.exchange.forex_application.model.Conversion;
import com.exchange.forex_application.repository.ConversionRepository;
import com.exchange.forex_application.response.ConversionResponse;
import com.exchange.forex_application.service.CurrencyConversionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Service
public class CurrencyConversionServiceImpl implements CurrencyConversionService {

    private final ConversionRepository conversionRepository;
	private Object savedExchangeRate;

    public CurrencyConversionServiceImpl(ConversionRepository conversionRepository) {
        this.conversionRepository = conversionRepository;
    }

    @Override
    @Transactional
    public ConversionResponse convert(BigDecimal amount, String fromCurrency, String toCurrency) {
        // Validate input
        validateInput(amount, fromCurrency, toCurrency);
        
        // Get exchange rate
        BigDecimal exchangeRate = getExchangeRate(fromCurrency, toCurrency);
        
        // Calculate converted amount
        BigDecimal convertedAmount = amount.multiply(exchangeRate)
                                         .setScale(4, RoundingMode.HALF_UP);
        
        // Create and save conversion
        Conversion conversion = new Conversion();
        ((Conversion) conversion).setConvertedAmount(amount);
        conversion.setToCurrency(fromCurrency.toUpperCase());
        conversion.setToCurrency(toCurrency.toUpperCase());
        conversion.setConvertedAmount(convertedAmount);
        conversion.setRateUsed(exchangeRate);
        conversion.setConversionDate(LocalDateTime.now());
        
        Conversion savedConversion = conversionRepository.save(conversion);
        
        // Return response
        return new ConversionResponse(
            savedConversion.getId(),
            savedConversion.getAmount(),
            savedConversion.getFromCurrency(),
            savedConversion.getToCurrency(),
            savedConversion.getConvertedAmount(),
            savedExchangeRate,
            savedConversion.getConversionDate()
        );
    }

    public Object getSavedExchangeRate() {
		return savedExchangeRate;
	}

	public void setSavedExchangeRate(Object savedExchangeRate) {
		this.savedExchangeRate = savedExchangeRate;
	}

	public ConversionRepository getConversionRepository() {
		return conversionRepository;
	}

	private void validateInput(BigDecimal amount, String fromCurrency, String toCurrency) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (fromCurrency == null || fromCurrency.length() != 3) {
            throw new IllegalArgumentException("Invalid from currency");
        }
        if (toCurrency == null || toCurrency.length() != 3) {
            throw new IllegalArgumentException("Invalid to currency");
        }
        if (fromCurrency.equalsIgnoreCase(toCurrency)) {
            throw new IllegalArgumentException("Currencies cannot be the same");
        }
    }

    private BigDecimal getExchangeRate(String fromCurrency, String toCurrency) {
        // Mock exchange rates
        if ("USD".equalsIgnoreCase(fromCurrency) && "EUR".equalsIgnoreCase(toCurrency)) {
            return new BigDecimal("0.95");
        } else if ("EUR".equalsIgnoreCase(fromCurrency) && "USD".equalsIgnoreCase(toCurrency)) {
            return new BigDecimal("1.05");
        }
        return new BigDecimal("1.00");
    }
}