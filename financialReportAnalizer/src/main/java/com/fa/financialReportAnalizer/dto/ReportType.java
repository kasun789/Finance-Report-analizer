package com.fa.financialReportAnalizer.dto;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ReportType {
    List<FinanceData> process(MultipartFile file) throws IOException;
}
