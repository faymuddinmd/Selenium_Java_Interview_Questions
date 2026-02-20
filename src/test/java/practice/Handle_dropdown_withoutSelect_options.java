package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_dropdown_withoutSelect_options {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
		
		driver.get("https://app.bestcase.com/Account/login/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys("faymuddin.mohammed@stretto.com");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("password1234");
		driver.findElement(By.xpath("//button[text()='Log In']")).click();
		driver.findElement(By.xpath("//button[text()='Add Event']")).click();
		driver.findElement(By.xpath("//input[@placeholder='Title']")).sendKeys("Heros");
		driver.findElement(By.xpath("//button[text()='Save']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//i[@id='dropdown-icon']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-primary btn-logout']")).click();
		

	}

}
