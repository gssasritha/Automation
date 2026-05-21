package com.qen.task.utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    public static Object[][] getLoginData(
            String filePath,
            String sheetName)
    throws Exception {

        FileInputStream fis =
        new FileInputStream(filePath);

        XSSFWorkbook workbook =
        new XSSFWorkbook(fis);

        XSSFSheet sheet =
        workbook.getSheet(sheetName);

        int rowCount =
        sheet.getPhysicalNumberOfRows();

        int colCount =
        sheet.getRow(0)
        .getPhysicalNumberOfCells();

        Object[][] data =
        new Object[rowCount - 1][colCount];

        for(int i = 1; i < rowCount; i++) {

            Row row = sheet.getRow(i);

            for(int j = 0; j < colCount; j++) {

                data[i - 1][j] =
                row.getCell(j).toString();
            }
        }

        workbook.close();

        return data;
    }
}
