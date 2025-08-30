package dto;

import java.math.BigDecimal;

public class ConversionResponse {
    private Long id;
    private BigDecimal convertedAmount;

    // Constructor
    public ConversionResponse(Object object, BigDecimal convertedAmount) {
        this.id = (Long) object;
        this.convertedAmount = convertedAmount;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public BigDecimal getConvertedAmount() {
        return convertedAmount;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setConvertedAmount(BigDecimal convertedAmount) {
        this.convertedAmount = convertedAmount;
    }
}