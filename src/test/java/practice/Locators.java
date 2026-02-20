package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {
	/* Login with url http://www.automationpractice.pl/index.php
	 * searching operation
	 */

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.automationpractice.pl/index.php");
		driver.manage().window().maximize();
		driver.findElement(By.name("search_query")).sendKeys("T-shirts");
		driver.findElement(By.name("submit_search")).click();
		driver.findElement(By.linkText("Blouse")).click();
		driver.quit();

	}

}
