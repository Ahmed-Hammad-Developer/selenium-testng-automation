package dataDriven.excelDataProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class uploadDownload {

    public static void main(String[] args) throws IOException, InterruptedException {
        String fruitName = "Apple";
        String updatedValue = "603";

        // Cross-platform Downloads folder path (works on Windows, macOS, and Linux)
        String fileName = Paths.get(System.getProperty("user.home"), "Downloads", "download.xlsx").toString();

        // Delete existing download.xlsx if present so we wait cleanly for the fresh download
        File downloadedFile = new File(fileName);
        if (downloadedFile.exists()) {
            downloadedFile.delete();
        }

        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
            driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");

            // Step 1: Download the Excel file
            driver.findElement(By.cssSelector("#downloadButton")).click();
            waitForFileDownload(downloadedFile, 10);

            // Step 2: Edit Excel - find Column ("price") and Row ("Apple"), then update cell
            int col = getColumnNumber(fileName, "price");
            int row = getRowNumber(fileName, fruitName);
            Assert.assertTrue(col > 0 && row > 0, "Target row or column not found in Excel.");
            Assert.assertTrue(updateCell(fileName, row, col, updatedValue));

            // Step 3: Upload the modified Excel file
            WebElement upload = driver.findElement(By.cssSelector("input[type='file']"));
            upload.sendKeys(fileName);

            // Step 4: Wait for success toast message to appear and then disappear
            By toastLocator = By.cssSelector(".Toastify__toast-body div:nth-child(2)");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(toastLocator));

            String toastText = driver.findElement(toastLocator).getText();
            System.out.println(toastText);
            Assert.assertEquals(toastText, "Updated Excel Data Successfully.");

            wait.until(ExpectedConditions.invisibilityOfElementLocated(toastLocator));

            // Step 5: Verify updated Excel data appears in the web table
            String priceColumn = driver.findElement(By.xpath("//div[text()='Price']")).getAttribute("data-column-id");
            String actualPrice = driver.findElement(
                    By.xpath("//div[text()='" + fruitName + "']/parent::div/parent::div/div[@id='cell-" + priceColumn + "-undefined']"))
                    .getText();
            System.out.println(actualPrice);
            Assert.assertEquals(actualPrice, updatedValue);

        } finally {
            driver.quit();
        }
    }

    private static void waitForFileDownload(File file, int timeoutSeconds) throws InterruptedException {
        int elapsed = 0;
        while ((!file.exists() || file.length() == 0) && elapsed < timeoutSeconds * 1000) {
            Thread.sleep(500);
            elapsed += 500;
        }
        if (!file.exists()) {
            throw new RuntimeException("Excel file did not download within " + timeoutSeconds + " seconds: " + file.getAbsolutePath());
        }
    }

    private static boolean updateCell(String fileName, int row, int col, String updatedValue) throws IOException {
        XSSFWorkbook workbook;
        try (FileInputStream fis = new FileInputStream(fileName)) {
            workbook = new XSSFWorkbook(fis);
        }

        try (workbook; FileOutputStream fos = new FileOutputStream(fileName)) {
            XSSFSheet sheet = workbook.getSheet("Sheet1");
            Row rowField = sheet.getRow(row - 1);
            Cell cellField = rowField.getCell(col - 1);
            if (cellField == null) {
                cellField = rowField.createCell(col - 1);
            }
            cellField.setCellValue(updatedValue);
            workbook.write(fos);
        }
        return true;
    }

    private static int getRowNumber(String fileName, String text) throws IOException {
        try (FileInputStream fis = new FileInputStream(fileName);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            XSSFSheet sheet = workbook.getSheet("Sheet1");
            Iterator<Row> rows = sheet.iterator();
            int k = 1;
            int rowIndex = -1;

            while (rows.hasNext()) {
                Row row = rows.next();
                Iterator<Cell> cells = row.cellIterator();

                while (cells.hasNext()) {
                    Cell cell = cells.next();
                    if (cell.getCellType() == CellType.STRING
                            && cell.getStringCellValue().trim().equalsIgnoreCase(text)) {
                        rowIndex = k;
                        break;
                    }
                }
                if (rowIndex != -1) {
                    break;
                }
                k++;
            }
            return rowIndex;
        }
    }

    private static int getColumnNumber(String fileName, String colName) throws IOException {
        try (FileInputStream fis = new FileInputStream(fileName);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            XSSFSheet sheet = workbook.getSheet("Sheet1");
            Iterator<Row> rows = sheet.iterator();
            Row firstRow = rows.next();
            Iterator<Cell> ce = firstRow.cellIterator();

            int k = 1;
            int column = 0;

            while (ce.hasNext()) {
                Cell value = ce.next();
                if (value.getCellType() == CellType.STRING
                        && value.getStringCellValue().trim().equalsIgnoreCase(colName)) {
                    column = k;
                    break;
                }
                k++;
            }
            System.out.println("Column index: " + column);
            return column;
        }
    }
}