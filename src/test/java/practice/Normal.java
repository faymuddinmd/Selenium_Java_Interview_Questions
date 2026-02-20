package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Normal {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		 
        // Maximize the window
        driver.manage().window().maximize();
 
        // Open Google
        driver.get("https://www.google.com");
 
        // Click on the "Gmail" link
        driver.findElement(By.linkText("Gmail")).click();
 
        // Print confirmation
        System.out.println("Clicked on Gmail link successfully!");
 
        // Close the browser
        driver.quit();

	}

}
