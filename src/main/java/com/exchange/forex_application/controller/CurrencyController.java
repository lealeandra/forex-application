/*
 * package com.exchange.forex_application.controller;
 * 
 * import org.springframework.web.bind.annotation.*; import
 * java.math.BigDecimal;
 * 
 * @RestController
 * 
 * @RequestMapping("/api/currency") public class CurrencyController {
 * 
 * @GetMapping("/convert") public String convertCurrency(
 * 
 * @RequestParam BigDecimal amount,
 * 
 * @RequestParam String fromCurrency,
 * 
 * @RequestParam String toCurrency) {
 * 
 * double mockRate = 0.95; // USD to EUR rate double converted =
 * amount.doubleValue() * mockRate;
 * 
 * return String.format("Converted %.2f %s to %.2f %s (Rate: %.2f)", amount,
 * fromCurrency, converted, toCurrency, mockRate); } }
 */
package com.exchange.forex_application.controller;

import java.math.BigDecimal;
import com.exchange.forex_application.service.CurrencyConversionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/currency")
public class CurrencyController {
    
    @Autowired
    private CurrencyConversionService conversionService;
    
    @GetMapping("/convert")
    public Object convertCurrency(
        @RequestParam BigDecimal amount,
        @RequestParam String fromCurrency,
        @RequestParam String toCurrency) {
        
        // This will save to database and return JSON
        return (Object) ((CurrencyConversionService) conversionService).convert(amount, fromCurrency, toCurrency);
    }
    
    // Keep the simple version as a separate endpoint for testing
    @GetMapping("/convert-test")
    public String convertCurrencyTest(
        @RequestParam BigDecimal amount,
        @RequestParam String fromCurrency,
        @RequestParam String toCurrency) {
        
        double mockRate = 0.95;
        double converted = amount.doubleValue() * mockRate;
        
        return String.format("Converted %.2f %s to %.2f %s (Rate: %.2f)", 
                           amount, fromCurrency, converted, toCurrency, mockRate);
    }
}