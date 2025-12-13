package com.fa.financialReportAnalizer.service.impl;

import com.fa.financialReportAnalizer.dao.ReportDao;
import com.fa.financialReportAnalizer.dto.FinanceData;
import com.fa.financialReportAnalizer.dto.ReportType;
import com.fa.financialReportAnalizer.dto.UpdateMarketPriceRequest;
import com.fa.financialReportAnalizer.dto.factory.ReportFactory;
import com.fa.financialReportAnalizer.model.MarketPriceHistory;
import com.fa.financialReportAnalizer.model.Report;
import com.fa.financialReportAnalizer.service.MarketPriceHistoryService;
import com.fa.financialReportAnalizer.service.ReportService;
import com.fa.financialReportAnalizer.util.RatioCalculatorUtil;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {
    private final ReportFactory reportFactory;
    private final ReportDao reportDao;
    private final MarketPriceHistoryService marketPriceHistoryService;

    ReportServiceImpl(ReportFactory reportFactory, ReportDao reportDao, MarketPriceHistoryService marketPriceHistoryService) {
        this.reportFactory = reportFactory;
        this.reportDao = reportDao;
        this.marketPriceHistoryService = marketPriceHistoryService;
    }

    @Override
    public void uploadReport(MultipartFile file) throws IllegalAccessException, IOException {
        if (file == null) {
            throw new IllegalAccessException("Can not perform");
        }

        String contentType = file.getContentType();
        ReportType reportType = reportFactory.createReport(contentType);
        List<FinanceData> financeDataList = reportType.process(file);

        ModelMapper modelMapper = new ModelMapper();

        List<Report> reports = financeDataList
                .stream()
                .map(data -> modelMapper.map(data, Report.class))
                .toList();

        reportDao.saveAll(reports);
    }

    @Override
    public List<FinanceData> getReportByCode(String code) {
        List<Report> reports = reportDao.findByCode(code);

        ModelMapper modelMapper = new ModelMapper();

        return reports
                .stream()
                .map(data -> modelMapper.map(data, FinanceData.class))
                .toList();
    }

    @Override
    public void updateMarketPrice(String code, UpdateMarketPriceRequest request) throws IllegalAccessException {
        if(request == null) {
            throw new IllegalAccessException("Request body can be empty");
        }
        List<Report> financeDataList = reportDao.findByCode(code);

        financeDataList.forEach(data -> {
            data.setMarketPrice(request.getMarketPrice());
            data.setDividendYield(RatioCalculatorUtil.calculate(data.getDps(), request.getMarketPrice(), true));
            data.setPriceToBook(RatioCalculatorUtil.calculate(request.getMarketPrice(), data.getBvps(), false));
        });

        reportDao.saveAll(financeDataList);

        MarketPriceHistory marketPriceHistory = new MarketPriceHistory();
        marketPriceHistory.setCode(code);
        marketPriceHistory.setOldMarketPrice(request.getMarketPrice());

        marketPriceHistoryService.save(marketPriceHistory);

    }
}
