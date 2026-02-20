package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login_Logout {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://app.bestcase.com/Account/login/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys("faymuddin.mohammed@stretto.com");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Password123@");
		driver.findElement(By.xpath("//button[text()='Log In']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//i[@id='dropdown-icon']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-primary btn-logout']")).click();
		

	}

}
