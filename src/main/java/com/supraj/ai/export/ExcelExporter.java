package com.supraj.ai.export;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.supraj.ai.model.TestCase;

public class ExcelExporter {

    public void export(List<TestCase> testCases) {

        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("AI Test Cases");

        // ===========================
        // Header Style
        // ===========================

        CellStyle headerStyle = workbook.createCellStyle();

        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerFont.setColor(IndexedColors.WHITE.getIndex());
        headerFont.setFontHeightInPoints((short) 12);

        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);

        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);

        // ===========================
        // Data Style
        // ===========================

        CellStyle dataStyle = workbook.createCellStyle();
        dataStyle.setWrapText(true);
        dataStyle.setVerticalAlignment(VerticalAlignment.TOP);

        dataStyle.setBorderTop(BorderStyle.THIN);
        dataStyle.setBorderBottom(BorderStyle.THIN);
        dataStyle.setBorderLeft(BorderStyle.THIN);
        dataStyle.setBorderRight(BorderStyle.THIN);

        // ===========================
        // Priority Styles
        // ===========================

        CellStyle highStyle = workbook.createCellStyle();
        highStyle.cloneStyleFrom(dataStyle);
        highStyle.setFillForegroundColor(IndexedColors.RED.getIndex());
        highStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        CellStyle mediumStyle = workbook.createCellStyle();
        mediumStyle.cloneStyleFrom(dataStyle);
        mediumStyle.setFillForegroundColor(IndexedColors.LIGHT_ORANGE.getIndex());
        mediumStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        CellStyle lowStyle = workbook.createCellStyle();
        lowStyle.cloneStyleFrom(dataStyle);
        lowStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
        lowStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        // ===========================
        // Header Row
        // ===========================

        String[] columns = {
                "Test Case ID",
                "Category",
                "Title",
                "Precondition",
                "Test Data",
                "Steps",
                "Expected Result",
                "Priority",
                "Severity"
        };

        Row header = sheet.createRow(0);

        for (int i = 0; i < columns.length; i++) {

            Cell cell = header.createCell(i);
            cell.setCellValue(columns[i]);
            cell.setCellStyle(headerStyle);
        }

        // ===========================
        // Data Rows
        // ===========================

        int rowNum = 1;

        for (TestCase tc : testCases) {

            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue(nullSafe(tc.getId()));
            row.createCell(1).setCellValue(nullSafe(tc.getCategory()));
            row.createCell(2).setCellValue(nullSafe(tc.getTitle()));
            row.createCell(3).setCellValue(nullSafe(tc.getPrecondition()));
            row.createCell(4).setCellValue(nullSafe(tc.getTestData()));

            // Convert List<String> steps to multiline string
            StringBuilder stepsBuilder = new StringBuilder();

            if (tc.getSteps() != null) {
                for (String step : tc.getSteps()) {
                    stepsBuilder.append(step).append("\n");
                }
            }

            row.createCell(5).setCellValue(stepsBuilder.toString().trim());

            row.createCell(6).setCellValue(nullSafe(tc.getExpectedResult()));

            Cell priorityCell = row.createCell(7);
            priorityCell.setCellValue(nullSafe(tc.getPriority()));

            row.createCell(8).setCellValue(nullSafe(tc.getSeverity()));

            // Apply normal style
            for (int i = 0; i <= 8; i++) {

                if (i == 7)
                    continue;

                row.getCell(i).setCellStyle(dataStyle);
            }

            // Priority Color

            String priority = nullSafe(tc.getPriority());

            if (priority.equalsIgnoreCase("High")) {

                priorityCell.setCellStyle(highStyle);

            } else if (priority.equalsIgnoreCase("Medium")) {

                priorityCell.setCellStyle(mediumStyle);

            } else {

                priorityCell.setCellStyle(lowStyle);
            }

            row.setHeight((short) -1);
        }

        // ===========================
        // Freeze Header
        // ===========================

        sheet.createFreezePane(0, 1);

        // ===========================
        // Auto Filter
        // ===========================

        sheet.setAutoFilter(
                new CellRangeAddress(
                        0,
                        rowNum - 1,
                        0,
                        columns.length - 1));

        // ===========================
        // Auto Size
        // ===========================

        for (int i = 0; i < columns.length; i++) {

            sheet.autoSizeColumn(i);
            sheet.setColumnWidth(i,
                    sheet.getColumnWidth(i) + 1500);
        }

        // ===========================
        // Save
        // ===========================

        try (FileOutputStream fos =
                     new FileOutputStream("Generated_TestCases.xlsx")) {

            workbook.write(fos);
            workbook.close();

            System.out.println("\n======================================");
            System.out.println("✅ Excel file generated successfully!");
            System.out.println("📄 File: Generated_TestCases.xlsx");
            System.out.println("======================================");

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    private String nullSafe(String value) {

        return value == null ? "" : value;
    }
}