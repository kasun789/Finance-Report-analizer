package com.fa.financialReportAnalizer.dao;

import com.fa.financialReportAnalizer.model.MarketPriceHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarketPriceHistoryDao extends JpaRepository<MarketPriceHistory, Integer> {
}
