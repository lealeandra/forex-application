/*
// * package dto;
 * 
 * public class ExchangeRateResponse { private String fromCurrency; private
 * String toCurrency; private double rate;
 * 
 * 
 * public ExchangeRateResponse(String fromCurrency, String toCurrency, double
 * rate) { this.fromCurrency = fromCurrency; this.toCurrency = toCurrency;
 * this.rate = rate; } public String getFromCurrency() { return fromCurrency; }
 * 
 * public String getToCurrency() { return toCurrency; }
 * 
 * public double getRate() { return rate; }
 * 
 * public void setFromCurrency(String fromCurrency) { this.fromCurrency =
 * fromCurrency; }
 * 
 * public void setToCurrency(String toCurrency) { this.toCurrency = toCurrency;
 * }
 * 
 * public void setRate(double rate) { this.rate = rate; } }
 */
package dto;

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

    private final ConversionRepository conversionRepository = null;
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${exchange-rate.api.key}")
    private String apiKey;

    @Value("${exchange-rate.api.base-url}")
    private String apiBaseUrl;

    @Override
    public ExchangeRateResponse getExchangeRate(String fromCurrency, String toCurrency) {
        // 1. Build URL (Example for Currencylayer)
        String url = String.format("%s/live?access_key=%s&source=%s&currencies=%s",
                apiBaseUrl, apiKey, fromCurrency, toCurrency);

        // 2. Make the external API call
        ExchangeRateResponse apiResponse = restTemplate.getForObject(url, ExchangeRateResponse.class);

        // 3. Return the response
        return apiResponse;
    }
}