package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;

public class ExcelUtils {
    private static final String FILE_PATH = "src/test/resources/TestData.xlsx";

    public static String getCellData(String sheetName, int rowNum, int colNum) throws Exception {
        FileInputStream file = new FileInputStream(FILE_PATH);
        Workbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheet(sheetName);
        DataFormatter formatter = new DataFormatter();
        String data = formatter.formatCellValue(sheet.getRow(rowNum).getCell(colNum));
        workbook.close();
        return data;
    }

    public static synchronized void writeResult(String sheetName, int rowNum, int colNum, String result) {
        try {
            FileInputStream file = new FileInputStream(FILE_PATH);
            Workbook workbook = new XSSFWorkbook(file);
            Sheet sheet = workbook.getSheet(sheetName);
            Row row = sheet.getRow(rowNum);
            if (row == null) row = sheet.createRow(rowNum);
            Cell cell = row.createCell(colNum);
            cell.setCellValue(result);

            FileOutputStream outFile = new FileOutputStream(FILE_PATH);
            workbook.write(outFile);
            workbook.close();
            outFile.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static synchronized void writeRowData(String sheetName, int rowNum, List<String> rowData) {
        try {
            FileInputStream file = new FileInputStream(FILE_PATH);
            Workbook workbook = new XSSFWorkbook(file);
            Sheet sheet = workbook.getSheet(sheetName);
            Row row = sheet.getRow(rowNum);
            if (row == null) row = sheet.createRow(rowNum);

            for (int i = 0; i < rowData.size(); i++) {
                Cell cell = row.createCell(i);
                cell.setCellValue(rowData.get(i));
            }

            FileOutputStream outFile = new FileOutputStream(FILE_PATH);
            workbook.write(outFile);
            workbook.close();
            outFile.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}