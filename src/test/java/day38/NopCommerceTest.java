package day38;

import java.time.Duration;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
//@Listeners(day38.ExtentReportMananger.class)

public class NopCommerceTest {
	
	WebDriver driver;
	@BeforeClass
	void setup()
	{
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
	}
	
	@Test(priority=1)
	void testlogo()
	{
		try
		{
		boolean flag=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed();
		Assert.assertEquals(flag, true);
		}
		catch(NoSuchElementException e)
		{
			Assert.assertTrue(false);
		}
	}

	@Test(priority=2)
	void testlogin()
	{
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("faheem@gmail.com");
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("password1234");
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
		
		try
		{
		boolean status = driver.findElement(By.xpath("//a[text()='My account']")).isDisplayed();
		Assert.assertEquals(status, false);
		}
		catch(NoSuchElementException e)
		{
			Assert.assertTrue(false);
		}
		
	}
	
	@Test(priority=3, dependsOnMethods= {"testlogin"})
	void testlogout()
	{
		driver.findElement(By.xpath("//a[text()='Log out']")).click();
		try
		{
		boolean id = driver.findElement(By.xpath("//a[text()='Register']")).isDisplayed();
		Assert.assertEquals(id, true);
		}
		catch(NoSuchElementException e)
		{
			Assert.assertTrue(false);
		}
		
	}
	@AfterClass
	void closeapp()
	{
		driver.quit();
	}
}
