package com.kontron.qdw.boundary.util;

import java.time.LocalDate;
import java.util.*;

import org.apache.poi.xssf.usermodel.*;

import com.kontron.qdw.dto.mv.MaterializedServiceMessageSearchDTO;
import com.kontron.qdw.dto.mv.report.FieldPerfReportResultDTO;

public class ExcelHelper {

    private final StyleCache styles;

    public enum CellFormat {
        TEXT(null), INTEGER("#,##0"), INTEGER_PLAIN("0"), PERCENT("0.00%"), DATE("yyyy-mm-dd"), BOOLEAN(null);

        private final String excelPattern;

        CellFormat(String excelPattern) {
            this.excelPattern = excelPattern;
        }

        public String getExcelPattern() {
            return excelPattern;
        }
    }

    private record StyleKey(short baseStyleIndex, CellFormat format) {
    }



    public ExcelHelper(XSSFWorkbook workbook) {
        styles = new StyleCache(workbook);
    }



    public void writeRawDataSheet(XSSFSheet sheet, FieldPerfReportResultDTO[] reportHeader, List<FieldPerfReportResultDTO[]> reportData) {
        int totalRows = reportData.size() + 1;

        writeRawDataRow(sheet, 0, reportHeader, totalRows);

        int rowIdx = 1;
        for (FieldPerfReportResultDTO[] dataRow : reportData) {
            writeRawDataRow(sheet, rowIdx++, dataRow, totalRows);
        }
    }

    public void writeRmaDataSheet(XSSFSheet sheet, List<MaterializedServiceMessageSearchDTO> details) {
        int rowIdx = 1;
        for (MaterializedServiceMessageSearchDTO dataRow : details) {
            writeRmaDataRow(sheet, rowIdx++, dataRow);
        }
    }



    private void writeRawDataRow(XSSFSheet sheet, int rowIdx, FieldPerfReportResultDTO[] dataRow, int totalRows) {
        XSSFRow row = getOrCreateRow(sheet, rowIdx);

        int colCount = dataRow != null ? dataRow.length : 0;
        for (int colIdx = 0; colIdx < colCount; colIdx++) {
            XSSFCell cell = getOrCreateCell(row, colIdx);

            FieldPerfReportResultDTO dto = dataRow[colIdx];
            if (dto == null || dto.getLabel() == null) {
                cell.setBlank();
            }
            else {
                CellFormat format = resolveRawDataFormat(rowIdx, colIdx, totalRows);
                writeParsedValue(cell, dto.getLabel(), format);
            }
        }
    }

    private CellFormat resolveRawDataFormat(int rowIdx, int colIdx, int totalRows) {
        if (rowIdx == 0 || colIdx == 0) {
            // Spalten- und Zeilen-Überschrift
            return CellFormat.TEXT;
        }

        int lastFourStart = totalRows - 4;
        if (rowIdx >= lastFourStart) {
            return ((rowIdx - lastFourStart) % 2 == 0) ? CellFormat.INTEGER : CellFormat.PERCENT;
        }

        return CellFormat.INTEGER;
    }

    private void writeParsedValue(XSSFCell cell, String raw, CellFormat format) {
        if (raw == null || raw.isBlank()) {
            cell.setBlank();
            return;
        }

        String trimmed = raw.trim();
        switch (format){
        case INTEGER -> {
            try {
                writeInteger(cell, Long.parseLong(trimmed.replace(".", "").replace(",", "")));
            }
            catch (NumberFormatException e) {
                writeText(cell, trimmed);
            }
        }
        case PERCENT -> {
            try {
                String normalized = trimmed.replace("%", "").trim().replace(",", ".");
                writePercent(cell, Double.parseDouble(normalized) / 100.0);
            }
            catch (NumberFormatException e) {
                writeText(cell, trimmed);
            }
        }
        default -> writeText(cell, trimmed);
        }
    }


    private void writeRmaDataRow(XSSFSheet sheet, int rowIdx, MaterializedServiceMessageSearchDTO dataRow) {
        XSSFRow row = getOrCreateRow(sheet, rowIdx);

        int colIdx = 0;
        writeIntegerPlain(getOrCreateCell(row, colIdx++), dataRow.getId());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getPlant());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getServiceOrder());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getServiceOrderType() == null ? "" : dataRow.getServiceOrderType().name());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getCountryName());

    }



    public XSSFRow getOrCreateRow(XSSFSheet sheet, int rowIdx) {
        XSSFRow row = sheet.getRow(rowIdx);
        if (row == null) {
            row = sheet.createRow(rowIdx);
        }
        return row;
    }

    public XSSFCell getOrCreateCell(XSSFRow row, int colIdx) {
        XSSFCell cell = row.getCell(colIdx);
        if (cell == null) {
            cell = row.createCell(colIdx);
        }
        return cell;
    }



    public void writeText(XSSFCell cell, String value) {
        if (value == null || value.isEmpty()) {
            cell.setBlank();
            return;
        }
        cell.setCellValue(value);
    }

    public void writeInteger(XSSFCell cell, Number value) {
        if (value == null) {
            cell.setBlank();
            return;
        }
        cell.setCellValue(value.doubleValue());
        styles.applyFormat(cell, CellFormat.INTEGER);
    }

    public void writeIntegerPlain(XSSFCell cell, Number value) {
        if (value == null) {
            cell.setBlank();
            return;
        }
        cell.setCellValue(value.doubleValue());
        styles.applyFormat(cell, CellFormat.INTEGER_PLAIN);
    }

    public void writePercent(XSSFCell cell, Double factor) {
        if (factor == null) {
            cell.setBlank();
            return;
        }
        cell.setCellValue(factor);
        styles.applyFormat(cell, CellFormat.PERCENT);
    }

    public void writeDate(XSSFCell cell, LocalDate value) {
        if (value == null) {
            cell.setBlank();
            return;
        }
        cell.setCellValue(value);
        styles.applyFormat(cell, CellFormat.DATE);
    }

    public void writeBoolean(XSSFCell cell, Boolean value) {
        if (value == null) {
            cell.setBlank();
            return;
        }
        cell.setCellValue(value);
    }



    private final class StyleCache {
        private final XSSFWorkbook workbook;
        private final XSSFDataFormat dataFormat;
        private final Map<StyleKey, XSSFCellStyle> cache = new HashMap<>();

        public StyleCache(XSSFWorkbook workbook) {
            this.workbook = workbook;
            this.dataFormat = workbook.createDataFormat();
        }

        public void applyFormat(XSSFCell cell, CellFormat format) {
            if (format.getExcelPattern() == null) {
                return;
            }

            XSSFCellStyle existing = cell.getCellStyle();
            StyleKey key = new StyleKey(existing.getIndex(), format);
            XSSFCellStyle styled = cache.computeIfAbsent(key, k -> {
                XSSFCellStyle copy = workbook.createCellStyle();
                copy.cloneStyleFrom(existing);
                copy.setDataFormat(dataFormat.getFormat(format.getExcelPattern()));
                return copy;
            });
            cell.setCellStyle(styled);
        }
    }

}
