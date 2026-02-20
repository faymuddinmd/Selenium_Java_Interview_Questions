package Tables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicPaginationTable {

	public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("http://192.168.1.23/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Login Process
        driver.findElement(By.xpath("//input[@placeholder='Enter your email']")).sendKeys("pradeep.c@smartdataglobal.in");
        driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("P@ssw0rd");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Navigate to SU Dashboard
        driver.findElement(By.xpath("//span[text()='Superadmin']")).click();
        driver.findElement(By.xpath("//li[text()='SU Dashboard']")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Get pagination info
        WebElement paginationElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'of') and not(contains(text(),'0–0 of 0'))]"))
        );
        String paginationText = paginationElement.getText();
        System.out.println("Pagination Text: " + paginationText);

        int totalRows = 0;
        if (paginationText.contains("of")) {
            String rowsText = paginationText.split("of")[1].replaceAll("[^0-9]", "").trim();
            totalRows = Integer.parseInt(rowsText);
            System.out.println("Total number of rows: " + totalRows);
        }

        // Get rows per page
        WebElement rowsPerPageElement = driver.findElement(By.xpath("//div[@role='combobox']"));
        int rowsPerPage = Integer.parseInt(rowsPerPageElement.getText().trim());
        System.out.println("Rows per page: " + rowsPerPage);

        // Calculate total pages
        int totalPages = (int) Math.ceil((double) totalRows / rowsPerPage);
        System.out.println("Total pages: " + totalPages);

        // Read table headers dynamically
        List<WebElement> headers = driver.findElements(By.xpath("//div[@role='row' and contains(@class, 'header')]//div[@role='columnheader']"));
        System.out.println("Table Headers:");
        for (WebElement header : headers) {
            System.out.print(header.getText() + "\t");
        }
        System.out.println("\n-----------------------------------------------------------");

        // Loop through all pages
        for (int page = 1; page <= totalPages; page++) {
            System.out.println("Fetching data from page: " + page);

            // Wait for rows to load
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='row' and not(contains(@class, 'header'))]")));
            List<WebElement> dataRows = driver.findElements(By.xpath("//div[@role='row' and not(contains(@class, 'header'))]"));

            // Loop through each row
            for (WebElement row : dataRows) {
                List<WebElement> columns = row.findElements(By.xpath(".//div[@role='gridcell']"));
                for (WebElement cell : columns) {
                    System.out.print(cell.getText() + "\t");
                }
                System.out.println();
            }

            // Click on the next page if not the last page
            if (page < totalPages) {
            	 boolean nextClicked = sud.goToNextPage();
                 if (nextClicked) {
                     Thread.sleep(3000); // Wait for new page data to load
                     wait.until(ExpectedConditions.stalenessOf(rows.get(0))); // Ensure new page has loaded
                 } else {
                     System.out.println("Next button not found or disabled. Stopping pagination.");
                     break; // Prevent infinite loop if Next button fails
                 }
             }
        }

        driver.quit();
    }
	}
        
	

	