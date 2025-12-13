package com.fa.financialReportAnalizer.dao;

import com.fa.financialReportAnalizer.model.Report;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ReportDao extends JpaRepository<Report, Integer> {
    @Query(value = "SELECT * FROM report WHERE code = :code", nativeQuery = true)
    List<Report> findByCode(@Param("code") String code);

    @Modifying
    @Transactional
    @Query(value = "UPDATE report SET market_price = :marketPrice WHERE code = :code", nativeQuery = true)
    void updateMarketPrice(@Param("code") String code, @Param("marketPrice") BigDecimal marketPrice);
}
