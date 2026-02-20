package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class AssignmentOne {
	WebDriver driver;
	@BeforeTest
	@Test
	@Parameters("browser")
	void setup(String br)
	{
		switch(br.toLowerCase())
		{
		case "chrome": driver = new ChromeDriver(); break;
		case "edge": driver = new EdgeDriver(); break;
		default : System.out.println("Invalid input");return;
		}
		
		driver.get("https://www.facebook.com/login/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("shabuddin81999");
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("password123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	@AfterTest
	void teardown()
	{
		driver.quit();
		
	}


	}
