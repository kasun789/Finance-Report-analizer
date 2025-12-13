package com.fa.financialReportAnalizer.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "portfolio")
public class Portfolio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "user_account_id", referencedColumnName = "id")
    private UserAccount userAccount;
    @ManyToOne
    @JoinColumn(name = "company_id", referencedColumnName = "id")
    private Company company;
    @Column(name = "quantity")
    private Integer quantity;
    @Column(name = "buy_price")
    private BigDecimal buyPrice;
    @Column(name = "buy_date", nullable = false)
    private LocalDateTime buyDate;


    @PrePersist
    public void onCreate() {
        this.buyDate = LocalDateTime.now();
    }
}
