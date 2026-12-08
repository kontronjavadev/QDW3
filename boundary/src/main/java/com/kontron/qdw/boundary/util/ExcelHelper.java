package com.kontron.qdw.boundary.util;

import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.poi.xssf.usermodel.*;

import com.kontron.qdw.dto.base.*;
import com.kontron.qdw.dto.material.MaterialNumberSetDTO;
import com.kontron.qdw.dto.mv.MaterializedServiceMessageSearchDTO;
import com.kontron.qdw.dto.mv.report.FieldPerfReportResultDTO;
import com.kontron.qdw.dto.mv.report.FieldPerfReportSearchObject;
import com.kontron.qdw.dto.service.RepairErrorCodeListDTO;

public class ExcelHelper {

    private final StyleCache styles;

    public enum CellFormat {
        TEXT(null), INTEGER("#,##0"), INTEGER_PLAIN("0"), PERCENT("0.00%"), DATE("dd.mm.yyyy"), MONTH_YEAR("mmm-yy"), BOOLEAN(null);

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

    public void writeCriteriaDataSheet(XSSFSheet sheet, FieldPerfReportSearchObject reportSearchObj) {
        writeMonthYear(getOrCreateCell(getOrCreateRow(sheet, 1), 1), LocalDate.now());

        writeDtoList(sheet, 4, 1, reportSearchObj.getMatNrs(), Function.identity());
        writeDto(sheet, 5, 1, reportSearchObj.getSelectedMatNrSet(), MaterialNumberSetDTO::getLabel);
        writeDtoList(sheet, 6, 1, reportSearchObj.getSelectedRmaTypes(), Function.identity());
        writeDtoList(sheet, 7, 1, reportSearchObj.getSupplier(), SupplierDTO::getName);
        writeDtoList(sheet, 8, 1, reportSearchObj.getCustomers(), CustomerDTO::getName);
        writeDtoList(sheet, 9, 1, reportSearchObj.getSelectedPlants(), PlantSearchDTO::getCode);
        writeTextList(sheet, 10, 1, reportSearchObj.getOrigins(), reportSearchObj.getSelectedOrigins(), 4, o -> o.isEmpty() ? "<Empty value>" : o);
        writeBoolean(getOrCreateCell(getOrCreateRow(sheet, 11), 1), BooleanUtils.isTrue(reportSearchObj.getEpidemic()));
        writeDto(sheet, 12, 1, reportSearchObj.getSelectedDistType(), Enum::name);
        writeDto(sheet, 13, 1, reportSearchObj.getRevNo(), Function.identity());

        writeDtoList(sheet, 14, 1, reportSearchObj.getpMatNrs(), Function.identity());
        writeDto(sheet, 15, 1, reportSearchObj.getDefCmpt(), Function.identity());
        writeDtoList(sheet, 16, 1, reportSearchObj.getSelectedErr(), RepairErrorCodeListDTO::getName);
        writeTextList(sheet, 17, 1, reportSearchObj.getErrGrps(), reportSearchObj.getSelectedErrGrps(), 4, o -> o.isEmpty() ? "<Empty value>" : o);
        writeInteger(getOrCreateCell(getOrCreateRow(sheet, 18), 1), reportSearchObj.getSelectedQualityPeriod());
        writeDto(sheet, 19, 1, reportSearchObj.getMatHier(), Function.identity());
        writeDto(sheet, 20, 1, reportSearchObj.getErrorId(), Function.identity());
        writeDto(sheet, 21, 1, reportSearchObj.getSelectedRmaCntType(), Enum::name);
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
        writeText(getOrCreateCell(row, colIdx++), dataRow.getCustomerName());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getExternalSupplierName());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getSupplierName());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getSerialNumber());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getParentSerialNumber());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getMaterialNumber());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getSapNumber());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getMaterialType());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getMaterialShortText());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getMaterialHierarchy());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getRevisionNumber());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getParentMaterialNumber());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getParentSapNumber());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getParentMaterialType());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getParentMaterialShortText());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getParentMaterialHierarchy());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getParentRevisionNumber());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getRmaType());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getOwnerLocation());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getFaultAnalysisCode());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getSymptomShortText());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getServiceName());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getErrorCodeGroup());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getErrorCodeName());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getTaskName());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getRepairTaskShortText());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getStateName());
        writeDate(getOrCreateCell(row, colIdx++), dataRow.getInternalArrivalDate());
        writeDate(getOrCreateCell(row, colIdx++), dataRow.getInternalShipmentDate());
        writeDate(getOrCreateCell(row, colIdx++), dataRow.getBasicStartDate());
        writeDate(getOrCreateCell(row, colIdx++), dataRow.getBasicEndDate());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getDesignator());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getDefectComponent());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getAnalysisText());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getInternalReport());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getExternalReport());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getCustomerReport());
        writeBoolean(getOrCreateCell(row, colIdx++), dataRow.isEpidemicFailure());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getErrorId());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getOrigin());
        writeBoolean(getOrCreateCell(row, colIdx++), dataRow.isCustomerFailure());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getCustomerGroup());
        writeDate(getOrCreateCell(row, colIdx++), dataRow.getSupplierArrivalDate());
        writeDate(getOrCreateCell(row, colIdx++), dataRow.getCustomerShipmentDate());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getDeliveryNoteNumber());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getRepairDescription());
        writeDate(getOrCreateCell(row, colIdx++), dataRow.getAssemblyDate());
        writeText(getOrCreateCell(row, colIdx++), dataRow.getAssemblyPO());
    }



    private <T> void writeDto(XSSFSheet sheet, int row, int col, T dto, Function<T, String> dtoMapper) {
        if (dto == null) {
            return;
        }
        writeText(getOrCreateCell(getOrCreateRow(sheet, row), col), dtoMapper.apply(dto));
    }

    private <T> void writeDtoList(XSSFSheet sheet, int row, int col, List<T> dtoList, Function<T, String> dtoMapper) {
        if (dtoList.isEmpty()) {
            return;
        }
        writeText(getOrCreateCell(getOrCreateRow(sheet, row), col), dtoList.stream()
                .map(dtoMapper)
                .collect(Collectors.joining(";;")));
    }

    private <T> void writeTextList(XSSFSheet sheet, int row, int col,
            List<T> fullDtoList, List<T> selDtoList, int threshold, Function<T, String> dtoMapper) {
        if (selDtoList.isEmpty()) {
            return;
        }

        if (fullDtoList.size() - selDtoList.size() > threshold) {
            writeDtoList(sheet, row, col, selDtoList, dtoMapper);
            return;
        }

        Collection<T> notList = CollectionUtils.subtract(fullDtoList, selDtoList);
        writeText(getOrCreateCell(getOrCreateRow(sheet, row), col), "NOT(" + notList.stream()
                .map(dtoMapper)
                .collect(Collectors.joining(";;")) + ")");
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

    public void writeMonthYear(XSSFCell cell, LocalDate value) {
        if (value == null) {
            cell.setBlank();
            return;
        }
        cell.setCellValue(value);
        styles.applyFormat(cell, CellFormat.MONTH_YEAR);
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
