package utils;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtils {

    public static Object[][] readExcelData(String filePath, String sheetName)
            throws IOException {
        try (FileInputStream input = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(input)) {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IOException("Excel sheet not found: " + sheetName);
            }

            Row header = sheet.getRow(sheet.getFirstRowNum());
            if (header == null || header.getLastCellNum() <= 0) {
                throw new IOException("Excel sheet has no header row: " + sheetName);
            }

            int columnCount = header.getLastCellNum();
            DataFormatter formatter = new DataFormatter();
            List<Object[]> rows = new ArrayList<>();

            for (int rowIndex = sheet.getFirstRowNum() + 1;
                 rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                if (row == null) {
                    continue;
                }

                String[] values = new String[columnCount];
                boolean hasData = false;
                for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                    Cell cell = row.getCell(columnIndex, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
                    values[columnIndex] = cell == null ? "" : formatter.formatCellValue(cell);
                    hasData |= !values[columnIndex].isEmpty();
                }

                if (hasData) {
                    rows.add(values);
                }
            }

            return rows.toArray(new Object[0][]);
        }
    }
}
