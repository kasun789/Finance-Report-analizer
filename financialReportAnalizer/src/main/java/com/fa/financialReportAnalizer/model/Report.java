package com.fa.financialReportAnalizer.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
@Table(name = "report")
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "company_name")
    private String companyName;
    @Column(name = "code")
    private String code;
    @Column(name = "year")
    private String year;
    @Column(name = "revenue")
    private BigDecimal revenue;
    @Column(name = "cos")
    private BigDecimal cos;
    @Column(name = "gross_profit")
    private BigDecimal grossProfit;
    @Column(name = "operation_profit")
    private BigDecimal operatingProfit;
    @Column(name = "net_profit")
    private BigDecimal netProfit;
    @Column(name = "total_assets")
    private BigDecimal totalAssets;
    @Column(name = "total_equity")
    private BigDecimal totalEquity;
    @Column(name = "total_liability")
    private BigDecimal totalLiability;
    @Column(name = "eps")
    private BigDecimal eps;
    @Column(name = "dps")
    private BigDecimal dps;
    @Column(name = "market_price")
    private BigDecimal marketPrice;
    @Column(name = "gross_profit_margin")
    private BigDecimal grossProfitMargin;
    @Column(name = "net_profit_margin")
    private BigDecimal netProfitMargin;
    @Column(name = "return_on_assets")
    private BigDecimal returnOnAssets;
    @Column(name = "return_on_equity")
    private BigDecimal returnOnEquity;
    @Column(name = "price_to_book")
    private BigDecimal priceToBook;
    @Column(name = "dividend_yield")
    private BigDecimal dividendYield;
    @Column(name = "bvps")
    private BigDecimal bvps;
    @Column(name = "nav")
    private BigDecimal nav;
}
