package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascripExecutor {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// first name
		//driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Hello");
		WebElement text = driver.findElement(By.xpath("//input[@id='name']"));
		js.executeScript("arguments[0].setAttribute('value','john')", text);
		
		// Radio option
		WebElement male_radio=driver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("arguments[0].click();", male_radio);
		
		// Check box option
		WebElement check=driver.findElement(By.xpath("//input[@id='tuesday']"));
		js.executeScript("arguments[0].click()", check);
		
		

	}

}
