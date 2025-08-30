package com.exchange.forex_application.dto;

import lombok.Data;
import java.util.Map;

public class ExchangeRateResponse {
	private boolean success;
	private String source;
	private Map<String, Double> quotes;
	// Getters and setters are created by @Data annotation (Lombok)

	public Double getRateForCurrency(String targetCurrency) {
		String key = source + targetCurrency; // e.g., "USDEUR"
		return quotes.get(key);
	}

	public void setSuccess(boolean b) {
		// TODO Auto-generated method stub

	}

	public void setSource(String string) {
		// TODO Auto-generated method stub

	}

}
