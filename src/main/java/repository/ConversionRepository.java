package repository;

import com.exchange.forex_application.model.CurrencyConversion; // This must be correct
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConversionRepository extends JpaRepository<CurrencyConversion, Long> {
}