/*
 * package com.exchange.forex_application.entity;
 * 
 * import jakarta.persistence.*; import lombok.Data; import
 * java.math.BigDecimal; import java.time.LocalDateTime; import java.util.UUID;
 * 
 * @Data
 * 
 * @Entity
 * 
 * @Table(name = "conversions") public class Conversion {
 * 
 * @Id
 * 
 * @GeneratedValue private UUID id; // This will be your unique transaction ID
 * 
 * private BigDecimal amount; private String fromCurrency; private String
 * toCurrency; private BigDecimal convertedAmount; private BigDecimal rateUsed;
 * 
 * private LocalDateTime timestamp;
 * 
 * @PrePersist protected void onCreate() { timestamp = LocalDateTime.now(); //
 * Auto-set the time }
 * 
 * public void setAmount(BigDecimal amount2) { // TODO Auto-generated method
 * stub
 * 
 * }
 * 
 * public void setFromCurrency(String fromCurrency2) { // TODO Auto-generated
 * method stub
 * 
 * }
 * 
 * public void setToCurrency(String toCurrency2) { // TODO Auto-generated method
 * stub
 * 
 * }
 * 
 * public void setConvertedAmount(BigDecimal convertedAmount2) { // TODO
 * Auto-generated method stub
 * 
 * }
 * 
 * public void setRateUsed(BigDecimal valueOf) { // TODO Auto-generated method
 * stub
 * 
 * }
 * 
 * public Object getId() { // TODO Auto-generated method stub return null; }
 * 
 * public BigDecimal getConvertedAmount1() { // TODO Auto-generated method stub
 * return null; }
 * 
 * public Object getFromCurrency() { // TODO Auto-generated method stub return
 * null; }
 * 
 * public Object getToCurrency() { // TODO Auto-generated method stub return
 * null; }
 * 
 * public Object getRateUsed() { // TODO Auto-generated method stub return null;
 * }
 * 
 * public BigDecimal getConvertedAmount() { // TODO Auto-generated method stub
 * return null; }
 * 
 * public BigDecimal getConvertedAmount11() { // TODO Auto-generated method stub
 * return null; }
 * 
 * 
 * 
 * }
 */
package com.exchange.forex_application.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "conversions")
public class Conversion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private BigDecimal amount;
    
    @Column(name = "from_currency")
    private String fromCurrency;
    
    @Column(name = "to_currency")
    private String toCurrency;
    
    @Column(name = "converted_amount")
    private BigDecimal convertedAmount;
    
    @Column(name = "rate_used")
    private BigDecimal rateUsed;
    
    @Column(name = "conversion_date")
    private LocalDateTime conversionDate;

	public void setAmount(BigDecimal amount2) {
		// TODO Auto-generated method stub
		
	}

	public void setFromCurrency(String upperCase) {
		// TODO Auto-generated method stub
		
	}

	public void setToCurrency(String upperCase) {
		// TODO Auto-generated method stub
		
	}

	public void setConvertedAmount(BigDecimal convertedAmount2) {
		// TODO Auto-generated method stub
		
	}

	public void setRateUsed(BigDecimal exchangeRate) {
		// TODO Auto-generated method stub
		
	}

	public void setConversionDate(LocalDateTime now) {
		// TODO Auto-generated method stub
		
	}

	public Object getId() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getAmount() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getFromCurrency() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getToCurrency() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getConvertedAmount() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getConversionDate() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setConvertedAmount1(BigDecimal amount2) {
		// TODO Auto-generated method stub
		
	}

	
    
    // Getters and setters
}