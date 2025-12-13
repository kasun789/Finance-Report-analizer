package com.fa.financialReportAnalizer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinanceData {
    private String companyName;
    private String code;
    private String year;
    private BigDecimal revenue;
    private BigDecimal cos;
    private BigDecimal grossProfit;
    private BigDecimal operatingProfit;
    private BigDecimal netProfit;
    private BigDecimal totalAssets;
    private BigDecimal totalEquity;
    private BigDecimal totalLiability;
    private BigDecimal eps;
    private BigDecimal dps;
    private BigDecimal marketPrice;
    private BigDecimal grossProfitMargin;
    private BigDecimal netProfitMargin;
    private BigDecimal returnOnAssets;
    private BigDecimal returnOnEquity;
    private BigDecimal priceToBook;
    private BigDecimal dividendYield;
    private BigDecimal bvps;
    private BigDecimal nav;
}
