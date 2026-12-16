// Step 1: Create an object for the XSSFWorkbook class to open the .xlsx Excel file
// FileInputStream fis = new FileInputStream("Testcases_Data.xlsx");
// Workbook workbook = new XSSFWorkbook(fis);

// Step 2: Get access to the target sheet inside the workbook
// Sheet sheet = workbook.getSheet("Testcases");

// Step 3: Get access to all rows of the sheet (total row count)
// int totalRows = sheet.getLastRowNum() + 1;

// Step 4: Access a specific row from all rows (e.g., header row at index 0 or data row at index r)
// Row headerRow = sheet.getRow(0);
// int totalCols = headerRow.getLastCellNum();
// Row currentRow = sheet.getRow(r);

// Step 5: Get access to all cells of the row
// for (int c = 0; c < totalCols; c++) {
//     Cell cell = currentRow.getCell(c);
// }

// Step 6: Access the data from Excel into arrays (e.g., a 2D String array)
// String[][] testData = new String[totalRows - 1][totalCols];
// testData[r - 1][c] = cell.toString();

//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.util.Arrays;
//
//public class dataDriven {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		String filePath = "src/test/java/Testcases_Data.xlsx";
//        String sheetName = "Testcases";
//
//        // Create object for XSSFWorkbook class (for .xlsx files) using try-with-resources
//        try (FileInputStream fis = new FileInputStream(filePath);
//             Workbook workbook = new XSSFWorkbook(fis)) {
//
//            // Get access to the sheet
//            Sheet sheet = workbook.getSheet(sheetName);
//            if (sheet == null) {
//                throw new IllegalArgumentException("Sheet not found: " + sheetName);
//            }
//
//            // Get access to all rows of the sheet (total physical/last row index)
//            int totalRows = sheet.getLastRowNum() + 1;
//
//            // Access a specific row from all rows (e.g., row 0 is the header row)
//            Row headerRow = sheet.getRow(0);
//            int totalCols = (headerRow != null) ? headerRow.getLastCellNum() : 0;
//
//            // Access the data from Excel into a 2D String array (skipping header row 0)
//            int dataRowCount = Math.max(0, totalRows - 1);
//            String[][] testData = new String[dataRowCount][totalCols];
//            DataFormatter formatter = new DataFormatter();
//
//            for (int r = 1; r < totalRows; r++) {
//                // Access specific row r from all rows
//                Row currentRow = sheet.getRow(r);
//
//                for (int c = 0; c < totalCols; c++) {
//                    // Get access to cell c of the current row and format its value as String
//                    Cell cell = (currentRow != null) ? currentRow.getCell(c) : null;
//                    testData[r - 1][c] = (cell != null) ? formatter.formatCellValue(cell).trim() : "";
//                }
//            }
//
//            // Print out the loaded array to verify
//            for (String[] rowData : testData) {
//                System.out.println(Arrays.toString(rowData));
//            }
//
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//	}
//
//}

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class dataDriven {

    // Identify Testcases column by scanning the entire 1st row
    // Once column is identified, scan entire Testcases column to identify the target testcase row
    // After grabbing the target testcase row, pull all data from that row and return it

    public ArrayList<String> getData(String testcaseName) throws IOException {
        ArrayList<String> a = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream("src/test/java/Testcases_Data.xlsx");
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            int sheets = workbook.getNumberOfSheets();
            for (int i = 0; i < sheets; i++) {
                // Match the actual sheet name in Testcases_Data.xlsx ("Testcases")
                if (workbook.getSheetName(i).equalsIgnoreCase("Testcases")) {
                    XSSFSheet sheet = workbook.getSheetAt(i);

                    // Identify Testcases column by scanning the entire 1st row
                    Iterator<Row> rows = sheet.iterator();
                    if (!rows.hasNext()) {
                        break;
                    }

                    Row firstrow = rows.next();
                    Iterator<Cell> ce = firstrow.cellIterator();
                    int k = 0;
                    int column = -1;

                    while (ce.hasNext()) {
                        Cell value = ce.next();
                        if (value.getCellType() == CellType.STRING
                                && value.getStringCellValue().trim().equalsIgnoreCase("TestCases")) {
                            column = k;
                            break;
                        }
                        k++;
                    }

                    if (column == -1) {
                        throw new IllegalStateException("'TestCases' column not found in header row.");
                    }

                    // Scan entire Testcases column to identify the target testcase row
                    while (rows.hasNext()) {
                        Row r = rows.next();
                        Cell testcaseCell = r.getCell(column);

                        if (testcaseCell != null
                                && testcaseCell.getCellType() == CellType.STRING
                                && testcaseCell.getStringCellValue().trim().equalsIgnoreCase(testcaseName)) {

                            // Pull all the data of that row and add to the list
                            Iterator<Cell> cv = r.cellIterator();
                            while (cv.hasNext()) {
                                Cell c = cv.next();
                                if (c.getCellType() == CellType.STRING) {
                                    a.add(c.getStringCellValue());
                                } else if (c.getCellType() == CellType.NUMERIC) {
                                    a.add(NumberToTextConverter.toText(c.getNumericCellValue()));
                                } else {
                                    a.add("");
                                }
                            }
                            break;
                        }
                    }
                    break;
                }
            }
        }
        return a;
    }

    public static void main(String[] args) throws IOException {
        dataDriven d = new dataDriven();
        ArrayList<String> data = d.getData("Purchase");
        System.out.println(data); // Expected output: [Purchase, vdvd, fsfe, ewre]
    }
}
