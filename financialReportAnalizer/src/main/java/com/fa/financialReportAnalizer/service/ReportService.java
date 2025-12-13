package com.fa.financialReportAnalizer.service;

import com.fa.financialReportAnalizer.dto.FinanceData;
import com.fa.financialReportAnalizer.dto.UpdateMarketPriceRequest;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ReportService {
    void uploadReport(MultipartFile file) throws IllegalAccessException, IOException;

    List<FinanceData> getReportByCode(String code);

    void updateMarketPrice(String code, UpdateMarketPriceRequest request) throws IllegalAccessException;
}
