package com.fa.financialReportAnalizer.dao;

import com.fa.financialReportAnalizer.model.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PortfolioDao extends JpaRepository<Portfolio, Integer> {
}
