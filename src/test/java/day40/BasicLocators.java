package day40;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BasicLocators {

	/*public static void main(String[] args) {

    WebDriver driver = new ChromeDriver();
    driver.get("https://demo-opencart.com/");
    driver.manage().window().maximize();
    //driver.findElement(By.linkText("Cameras")).click();
    List<WebElement>header = driver.findElements(By.className("nav-item dropdown"));
    System.out.println("no of links: "+header.size());
    //driver.close();

	}*/
	
	public static void main(String[] args) {
        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        


        try {
            // Navigate to the URL
            driver.get("https://demo-opencart.com/");
            driver.manage().window().maximize();

            // Find elements using a CSS selector
            List<WebElement> header = driver.findElements(By.cssSelector(".nav-item.dropdown"));
            System.out.println("Number of links: " + header.size());

            // Print the text of each link (optional)
            for (WebElement link : header) {
                System.out.println(link.getText());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Clean up and close the browser
            driver.quit();
        }
    }

}
