package com.fa.financialReportAnalizer.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "user_account")
public class UserAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "buy_power")
    private BigDecimal buyPower;
    @Column(name = "dividend_income")
    private BigDecimal dividendIncome;
}
