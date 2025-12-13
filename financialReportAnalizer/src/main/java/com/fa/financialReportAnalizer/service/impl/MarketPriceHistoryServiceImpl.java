package com.fa.financialReportAnalizer.service.impl;

import com.fa.financialReportAnalizer.dao.MarketPriceHistoryDao;
import com.fa.financialReportAnalizer.model.MarketPriceHistory;
import com.fa.financialReportAnalizer.service.MarketPriceHistoryService;
import org.springframework.stereotype.Service;

@Service
public class MarketPriceHistoryServiceImpl implements MarketPriceHistoryService {
    private final MarketPriceHistoryDao marketPriceHistoryDao;

    MarketPriceHistoryServiceImpl(MarketPriceHistoryDao marketPriceHistoryDao) {
        this.marketPriceHistoryDao = marketPriceHistoryDao;
    }

    public void save(MarketPriceHistory marketPriceHistory) {
        marketPriceHistoryDao.save(marketPriceHistory);
    }
}
