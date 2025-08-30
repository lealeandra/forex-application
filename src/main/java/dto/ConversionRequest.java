package dto;
import lombok.Data;
import java.math.BigDecimal;
public class ConversionRequest {
	  private BigDecimal amount;
	    private String fromCurrency;
	    private String toCurrency;

}
