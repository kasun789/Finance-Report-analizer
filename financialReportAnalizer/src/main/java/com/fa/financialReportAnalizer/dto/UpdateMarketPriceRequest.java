package com.fa.financialReportAnalizer.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class UpdateMarketPriceRequest {
    private BigDecimal marketPrice;
}
