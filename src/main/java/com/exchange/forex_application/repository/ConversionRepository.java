package com.exchange.forex_application.repository;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.query.sqm.tree.expression.Conversion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConversionRepository extends JpaRepository<Conversion, UUID> {
    // Find all conversions within a date range (for history)
    Page<Conversion> findByTimestampBetween(LocalDateTime start, LocalDateTime end, Pageable pageable);

	com.exchange.forex_application.model.Conversion save(
			com.exchange.forex_application.model.Conversion conversion);
}