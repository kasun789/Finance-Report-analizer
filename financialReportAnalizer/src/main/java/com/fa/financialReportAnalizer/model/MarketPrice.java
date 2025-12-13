package com.fa.financialReportAnalizer.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "market_price")
public class MarketPrice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "company_id", referencedColumnName = "id")
    private Company company;
    @Column(name = "current_price")
    private BigDecimal currentPrice;
    @Column(name = "last_update")
    private LocalDateTime lastUpdate;

    @PrePersist
    public void onCreate() {
        this.lastUpdate = LocalDateTime.now();
    }
}
