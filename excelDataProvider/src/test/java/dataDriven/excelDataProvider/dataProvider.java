//package dataDriven.excelDataProvider;
//
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
//
//public class dataProvider {
//
//    // Step 1: Link the @Test method to the DataProvider using its name ("driveTest")
//    // Step 2: Match the method parameters (String, String, int) to each row of Object[][]
//    @Test(dataProvider = "driveTest")
//    public void testCaseData(String greeting, String communication, int id) {
//        System.out.println(greeting + " " + communication + " " + id);
//    }
//
//    // Step 3: Define @DataProvider with a name and return Object[][] (not void)
//    @DataProvider(name = "driveTest")
//    public Object[][] getData() {
//        // Step 4: Each inner array represents one test execution (3 sets = 3 test runs)
//        Object[][] data = {
//            {"hello", "text", 1},
//            {"bye", "message", 143},
//            {"solo", "call", 453}
//        };
//        return data;
//    }
//}

package dataDriven.excelDataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProvider {

    // Step 1: Pass the 3 Excel columns as parameters to @Test
    @Test(dataProvider = "driveTest")
    public void testCaseData(String greeting, String communication, int id) {
        System.out.println(greeting + " " + communication + " " + id);
    }

    // Step 2: Read rows from Excel and return Object[][] for TestNG
    @DataProvider(name = "driveTest")
    public Object[][] getData() throws IOException {
    	String filePath = "src/test/java/dataDriven/excelDataProvider/Communication_Data.xlsx";
        String sheetName = "Sheet1";

        try (FileInputStream fis = new FileInputStream(filePath);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException("Sheet not found: " + sheetName);
            }

            // Step 3: Calculate data rows (excluding header row 0) and columns
            int totalRows = sheet.getPhysicalNumberOfRows();
            int dataRowCount = Math.max(0, totalRows - 1);
            Row headerRow = sheet.getRow(0);
            int colCount = (headerRow != null) ? headerRow.getLastCellNum() : 0;

            Object[][] data = new Object[dataRowCount][colCount];
            DataFormatter formatter = new DataFormatter();

            // Step 4: Loop through data rows (starting at row index 1) and map cell types
            for (int r = 1; r < totalRows; r++) {
                Row row = sheet.getRow(r);
                for (int c = 0; c < colCount; c++) {
                    Cell cell = (row != null) ? row.getCell(c) : null;

                    if (cell == null) {
                        data[r - 1][c] = "";
                    } else if (c == 2 && cell.getCellType() == CellType.NUMERIC) {
                        // Convert numeric id column to int to match `int id` parameter
                        data[r - 1][c] = (int) cell.getNumericCellValue();
                    } else {
                        data[r - 1][c] = formatter.formatCellValue(cell);
                    }
                }
            }

            return data;
        }
    }
}