package com.fa.financialReportAnalizer.util;

import org.springframework.boot.context.properties.bind.DefaultValue;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class RatioCalculatorUtil {
    public static BigDecimal calculate(BigDecimal numerator, BigDecimal denominator, Boolean isPercentage) {
        if (denominator == null || denominator.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }

        if (isPercentage) {
            return numerator
                    .divide(denominator, 6, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
        }

        return numerator
                .divide(denominator, 6, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculate(BigDecimal numerator1, BigDecimal numerator2, BigDecimal denominator) {
        if (denominator == null || denominator.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return numerator1
                .multiply(numerator2)
                .divide(denominator, 6, RoundingMode.HALF_UP);
    }
}
