package day40;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExplicityWaitProgram {

	public static void main(String[] args) 
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10)); // declaration
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		WebElement txtuser=mywait.until(ExpectedConditions. visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));
		txtuser.sendKeys("Admin");
		
		WebElement txtpassword=mywait.until(ExpectedConditions. visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
		txtpassword.sendKeys("admin123");
		
		WebElement Loginbut=mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
		Loginbut.click();
		
		

	}

}
