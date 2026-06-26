package com.sahil.telephony.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class ExcelDataReader {

    private ExcelDataReader() {
    }

    public static List<String[]> readSheet(String resourcePath, String sheetName) {
        List<String[]> rows = new ArrayList<>();
        try (InputStream input = ExcelDataReader.class.getClassLoader().getResourceAsStream(resourcePath);
             Workbook workbook = new XSSFWorkbook(input)) {
            Sheet sheet = workbook.getSheet(sheetName);
            Iterator<Row> iterator = sheet.iterator();
            if (iterator.hasNext()) {
                iterator.next(); // skip header
            }
            while (iterator.hasNext()) {
                Row row = iterator.next();
                rows.add(new String[]{
                        getCell(row, 0),
                        getCell(row, 1),
                        getCell(row, 2)
                });
            }
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read Excel data: " + resourcePath, e);
        }
        return rows;
    }

    private static String getCell(Row row, int index) {
        Cell cell = row.getCell(index, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
        cell.setCellType(CellType.STRING);
        return cell.getStringCellValue().trim();
    }
}
