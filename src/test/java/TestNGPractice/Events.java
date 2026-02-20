package TestNGPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Events {
	WebDriver driver;
	@Test	
	void DashboardEvent() throws InterruptedException
	{
	
	driver = new ChromeDriver();
	
	driver.get("https://app-stg.bestcase.com/Account/login/login");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
	driver.manage().window().maximize();
	driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys("faymuddin.mohammed@stretto.com");
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("password123");
	driver.findElement(By.xpath("//button[text()='Log In']")).click();
	driver.findElement(By.xpath("//button[text()='Add Event']")).click();
	driver.findElement(By.xpath("//input[@placeholder='Title']")).sendKeys("Home");
	driver.findElement(By.xpath("//button[text()='Save']")).click();
	driver.findElement(By.xpath("//button[@aria-label='Close']//i[@class='mdi mdi-close']")).click();
	driver.findElement(By.xpath("//button[normalize-space()='Dismiss All Reminders']")).click();
	Thread.sleep(5000);
	driver.findElement(By.xpath("//i[@id='dropdown-icon']")).click();
	driver.findElement(By.xpath("//button[@class='btn btn-primary btn-logout']")).click();
	}
	
	void EventCalendar() throws InterruptedException
	{
		driver.get("https://app.bestcase.com/Account/login/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys("faymuddin.mohammed@stretto.com");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("password123");
		driver.findElement(By.xpath("//button[text()='Log In']")).click();
		driver.findElement(By.xpath("//span[@class='align-self-center']")).click();
		driver.findElement(By.xpath("//a[text()='SHOW FULL DAY']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//i[@id='dropdown-icon']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-primary btn-logout']")).click();
		
		
	}
	

}
