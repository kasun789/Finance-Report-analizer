package com.fa.financialReportAnalizer.dto.factory;

import com.fa.financialReportAnalizer.dto.ReportType;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;
import java.util.Map;

@Component
public class ReportFactory {
    private final Map<String, ReportType> reportTypeMap;

    ReportFactory(Map<String, ReportType> reportTypeMap) {
        this.reportTypeMap = reportTypeMap;
    }

    public ReportType createReport(String contentType) {
        return reportTypeMap.get(contentType);
    }
}
