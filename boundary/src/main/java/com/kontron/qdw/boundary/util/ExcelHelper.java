package com.kontron.qdw.boundary.util;

import java.io.*;
import java.net.URL;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.ClientAnchor.AnchorType;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.usermodel.*;

import com.kontron.qdw.dto.mv.report.FieldPerfReportResultDTO;

public class ExcelHelper {

    /**
     * Prevent instantiation
     */
    ExcelHelper() {
        // privater ctor für Hilfsklasse
    }



    public static void writeRawDataSheet(XSSFSheet sheet, FieldPerfReportResultDTO[] reportHeader, List<FieldPerfReportResultDTO[]> reportData) {
        writeRow(sheet, 0, reportHeader);

        int rowIdx = 1;
        for (FieldPerfReportResultDTO[] dataRow : reportData) {
            writeRow(sheet, rowIdx++, dataRow);
        }
    }

    private static void writeRow(XSSFSheet sheet, int rowIdx, FieldPerfReportResultDTO[] values) {
        XSSFRow row = sheet.getRow(rowIdx);
        if (row == null) {
            row = sheet.createRow(rowIdx);
        }

        int colCount = values != null ? values.length : 0;
        for (int colIdx = 0; colIdx < colCount; colIdx++) {
            XSSFCell cell = row.getCell(colIdx);
            if (cell == null) {
                cell = row.createCell(colIdx);
            }

            FieldPerfReportResultDTO dto = values[colIdx];
            if (dto == null || dto.getLabel() == null) {
                cell.setBlank();
            }
            else {
                cell.setCellValue(dto.getLabel());
            }
        }
    }


    /**
     * Write a 2-dim array into an excel
     *
     * @param path
     * @param data
     * @return the file
     */
    public static File writeSimpleDataToXLSX(String path, String[][] data) {
        try (XSSFWorkbook wb = new XSSFWorkbook()) {
            XSSFSheet sheet = wb.createSheet(Constants.EXCELSHEET_COMPANY_NAME);

            int rowCounter = 0;
            int colCounter = 0;

            for (String[] rowData : data) {
                XSSFRow row = sheet.createRow(rowCounter++);
                colCounter = 0;

                for (String s : rowData) {
                    if (s == null) {
                        row.createCell(colCounter++);
                    }
                    else {
                        try {
                            Double d = Double.parseDouble(s);
                            row.createCell(colCounter++).setCellValue(d);
                        }
                        catch (NumberFormatException e) {
                            row.createCell(colCounter++).setCellValue(s);
                        }
                    }
                }
            }

            // Adjust width of columns
            for (int i = 0; i < colCounter; i++) {
                sheet.autoSizeColumn(i);
            }

            try (FileOutputStream fileOutputStream = new FileOutputStream(path)) {
                wb.write(fileOutputStream);
            }
            catch (Exception e) {
                e.printStackTrace();
                throw new IllegalStateException("Could not save file content!", e);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return new File(path);
    }


    /**
     * This method is used to set the styles for all the headers of the excel sheet.
     *
     * @param sampleWorkBook - Name of the workbook.
     * @param mandatory
     * @return cellStyle - Styles for the Header data of Excel sheet.
     */
    public static XSSFCellStyle setHeaderStyle(XSSFWorkbook sampleWorkBook, boolean mandatory) {
        XSSFFont font = sampleWorkBook.createFont();
        // font.setFontName(HSSFFont.FONT_ARIAL);
        font.setFontName("Calibri");
        font.setBold(true);

        if (mandatory) {
            font.setColor(IndexedColors.AQUA.getIndex());
        }
        else {
            font.setColor(IndexedColors.BLACK.getIndex());
        }

        XSSFCellStyle style = sampleWorkBook.createCellStyle();
        style.setFont(font);
        style.setWrapText(true);
        style.setAlignment(HorizontalAlignment.LEFT);
        style.setVerticalAlignment(VerticalAlignment.TOP);
        style.setBorderRight(BorderStyle.THIN);
        style.setRightBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderBottom(BorderStyle.THIN);
        style.setBottomBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderLeft(BorderStyle.THIN);
        style.setLeftBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderTop(BorderStyle.THIN);
        style.setTopBorderColor(IndexedColors.BLACK.getIndex());
        style.setFillBackgroundColor(IndexedColors.GREEN.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        return style;
    }



    static void addLogoToCoverSheet(XSSFWorkbook wb, XSSFSheet coverSheet) throws FileNotFoundException, IOException {
        XSSFCreationHelper helper = wb.getCreationHelper();

        // Add picture data to this workbook.
        URL fileURL = ExcelHelper.class.getResource("/company_logo_excel.png"); // /D:/server/wildfly31/bin/content/gpeintern.war/WEB-INF/classes/<FILE>

        int pictureIdx;
        try (InputStream is = fileURL.openStream()) {
            byte[] bytes = IOUtils.toByteArray(is);
            pictureIdx = wb.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
        }


        XSSFDrawing drawing = coverSheet.createDrawingPatriarch();
        XSSFClientAnchor anchor = helper.createClientAnchor();

        /*
         * Problem mit resize und anchor: https://stackoverflow.com/questions/75056046/resize-image-on-workbook-sheet-does-not-work-in-apache-poi
         * 
         * pict.resize(); pict.resize(0.1, 0.1); The Problem: When the top-left corner of the picture is in the very first row (Row1 = 0)
         * or the very first column (Col1 = 0), the resizing logic gets confused and does not calculate the size of the picture correctly.
         * 
         * Why does Picture.resize() fix it? When you call Picture.resize() first, it makes sure the picture is placed correctly in its cell and
         * calculates the bottom-right position properly.This step "fixes" any confusion about the picture's position.
         * 
         * Why does scaling (resize(double scaleX, double scaleY)) work after that? Once the picture has a correct starting position and
         * bottom-right corner, the scaling logic has the right reference points to resize the picture.
         */

        // Set top-left corner of the picture, subsequent call of Picture#resize() will operate relative to it
        anchor.setCol1(0);
        anchor.setRow1(1);

        anchor.setAnchorType(AnchorType.DONT_MOVE_AND_RESIZE);
        XSSFPicture pict = drawing.createPicture(anchor, pictureIdx);
        pict.resize();
        pict.resize(0.5);
    }

}
