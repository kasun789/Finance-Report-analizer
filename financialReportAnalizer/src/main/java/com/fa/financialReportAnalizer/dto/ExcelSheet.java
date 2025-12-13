package com.fa.financialReportAnalizer.dto;

import com.fa.financialReportAnalizer.util.RatioCalculatorUtil;
import org.apache.poi.ss.usermodel.*;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;

@Component("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
public class ExcelSheet implements ReportType {

    @Override
    public List<FinanceData> process(MultipartFile file) throws IOException {
        List<FinanceData> financeDataList = new ArrayList<>();

        Workbook workbook = WorkbookFactory.create(file.getInputStream());
        Sheet sheet = workbook.getSheetAt(0);

        Row headerRow = sheet.getRow(0);
        Map<String, Integer> headerMap = getHeaderMap(headerRow);

        for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
            Row row = sheet.getRow(i);

            if (row == null || isRowEmpty(row)) continue;

            FinanceData financeData = new FinanceData();
            financeData.setCompanyName(getCellValue(row.getCell(headerMap.get("Company Name"))));
            financeData.setCode(getCellValue(row.getCell(headerMap.get("Code"))));
            financeData.setYear(getCellValue(row.getCell(headerMap.get("Year"))));
            financeData.setRevenue(new BigDecimal(getCellValue(row.getCell(headerMap.get("Revenue")))));
            financeData.setCos(new BigDecimal(getCellValue(row.getCell(headerMap.get("Cost of Sales")))));
            financeData.setGrossProfit(new BigDecimal(getCellValue(row.getCell(headerMap.get("Gross Profit")))));
            financeData.setOperatingProfit(new BigDecimal(getCellValue(row.getCell(headerMap.get("Operating Profit")))));
            financeData.setNetProfit(new BigDecimal(getCellValue(row.getCell(headerMap.get("Net Profit")))));
            financeData.setTotalAssets(new BigDecimal(getCellValue(row.getCell(headerMap.get("Total Assets")))));
            financeData.setTotalEquity(new BigDecimal(getCellValue(row.getCell(headerMap.get("Total Equity")))));
            financeData.setTotalLiability(new BigDecimal(getCellValue(row.getCell(headerMap.get("Total Liabilities")))));
            financeData.setEps(new BigDecimal(getCellValue(row.getCell(headerMap.get("EPS")))));
            financeData.setDps(new BigDecimal(getCellValue(row.getCell(headerMap.get("DPS")))));
            financeData.setMarketPrice(new BigDecimal(getCellValue(row.getCell(headerMap.get("Market Price")))));

            // calculated values
            financeData.setGrossProfitMargin(RatioCalculatorUtil.calculate(financeData.getGrossProfit(), financeData.getRevenue(), true));
            financeData.setNetProfitMargin(RatioCalculatorUtil.calculate(financeData.getNetProfit(), financeData.getRevenue(), true));
            financeData.setReturnOnAssets(RatioCalculatorUtil.calculate(financeData.getNetProfit(), financeData.getTotalAssets(), true));
            financeData.setReturnOnEquity(RatioCalculatorUtil.calculate(financeData.getNetProfit(), financeData.getTotalEquity(), true));
            financeData.setDividendYield(RatioCalculatorUtil.calculate(financeData.getDps(), financeData.getMarketPrice(), true));
            financeData.setBvps(RatioCalculatorUtil.calculate(financeData.getTotalEquity(), financeData.getEps(), financeData.getNetProfit()));
            financeData.setPriceToBook(RatioCalculatorUtil.calculate(financeData.getMarketPrice(), financeData.getBvps(), false));
            financeData.setNav(RatioCalculatorUtil.calculate(financeData.getTotalAssets(), financeData.getEps(), financeData.getNetProfit()));

            financeDataList.add(financeData);
        }

        return financeDataList;
    }

    private String getCellValue(Cell cell) {
        if (cell == null) return " ";

        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> String.valueOf(cell.getNumericCellValue());
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> cell.getCellFormula();
            default -> "";
        };
    }

    private Map<String, Integer> getHeaderMap(Row headerRow) {
        Map<String, Integer> headerMap = new HashMap<>();

        for (Cell cell : headerRow) {
            String headerName = cell.getStringCellValue().trim();
            headerMap.put(headerName, cell.getColumnIndex());
        }

        return headerMap;
    }

    private boolean isRowEmpty(Row row) {
        if (row == null) return true;

        for (int i = row.getFirstCellNum(); i < row.getLastCellNum(); i++) {
            Cell cell = row.getCell(i);
            if (cell != null && cell.getCellType() != CellType.BLANK) {
                return false;
            }
        }
        return true;
    }

    public static class Portfolio {
    }
}
