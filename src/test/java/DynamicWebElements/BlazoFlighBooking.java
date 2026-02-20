package DynamicWebElements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class BlazoFlighBooking {

	 public static void main(String[] args) throws InterruptedException 
	    {
	        // Optional: Setup if using WebDriverManager
	        // WebDriverManager.chromedriver().setup();

	        WebDriver driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();
	        driver.get("https://blazedemo.com/");

	        // Select departure city
	        Select departure = new Select(driver.findElement(By.name("fromPort")));
	        departure.selectByIndex(2);
	        String selectedDeparture = departure.getFirstSelectedOption().getText();
	        System.out.println("Departure selected as: " + selectedDeparture);
	        

	        // Select destination city
	        Select destination = new Select(driver.findElement(By.name("toPort")));
	        destination.selectByIndex(0);
	        String selectedDestination = destination.getFirstSelectedOption().getText();
	        System.out.println("Destination selected as: " + selectedDestination);

	        // Click "Find Flights"
	        System.out.println("Finding the flights...");
	        driver.findElement(By.xpath("//input[@value='Find Flights']")).click();

	        // Get all table rows (skip header row)
	        List<WebElement> rows = driver.findElements(By.xpath("//table[@class='table']//tr"));

	        float minPrice = Float.MAX_VALUE;
	        int minIndex = -1;

	        for (int i = 1; i < rows.size(); i++) 
	        { // start from 1 to skip header
	            try {
	                WebElement priceCell = rows.get(i).findElement(By.xpath("./td[6]"));
	                String amtWithDollar = priceCell.getText().replace("$", "").trim();
	                float price = Float.parseFloat(amtWithDollar);
	                System.out.println("Row " + i + " price: $" + price);

	                if (price < minPrice) {
	                    minPrice = price;
	                    minIndex = i;
	                }
	            } catch (Exception e) {
	                System.out.println("Error parsing price on row " + i);
	            }
	        }

	        System.out.println("Lowest price found: $" + minPrice + " at row " + minIndex);

	        // Click "Choose This Flight" button for the row with the lowest price
	        if (minIndex != -1) 
	        {
	            WebElement chooseButton = rows.get(minIndex).findElement(By.xpath("./td[1]/input"));
	            chooseButton.click();
	        } else 
	        {
	            System.out.println("No valid flight found.");
	        }
	        driver.findElement(By.xpath("//input[@id='inputName']")).sendKeys("Mohammad");
	        driver.findElement(By.xpath("//input[@id='address']")).sendKeys("123 SaroorNagar");
	        driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Hyderabad");
	        driver.findElement(By.xpath("//input[@id='state']")).sendKeys("Telangana");
	        driver.findElement(By.xpath("//input[@id='zipCode']")).sendKeys("12345");
	        Thread.sleep(5000);
	        Select dropdown = new Select(driver.findElement(By.xpath("//select[@id='cardType']")));
	        dropdown.selectByIndex(1);
	        
	        driver.findElement(By.xpath("//input[@id='creditCardNumber']")).sendKeys("1234567890");
	        driver.findElement(By.xpath("//input[@id='creditCardMonth']")).sendKeys("03");
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("window.scrollBy(0, 500)");
	        driver.findElement(By.xpath("//input[@id='creditCardYear']")).sendKeys("2025");
	        driver.findElement(By.xpath("//input[@id='nameOnCard']")).sendKeys("MOHAMMAD FAYMUDDIN");
	        driver.findElement(By.xpath("//input[@type='submit']")).click();
	        WebElement confirmationHeader = driver.findElement(By.xpath("//h1[text()='Thank you for your purchase today!']"));
	        String headerText = confirmationHeader.getText();
	        System.out.println("Confirmation Message: " + headerText);

	        

	        // Quit the browser
	        driver.quit();
	    }
	}


