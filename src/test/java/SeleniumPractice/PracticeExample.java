package SeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeExample {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://app-stg.bestcase.com/Account/login/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@name='UserName']")).sendKeys("faymuddin.mohammed@stretto.com");
		driver.findElement(By.xpath("//input[@name='Password']")).sendKeys("Password123@");
		driver.findElement(By.xpath("//button[@value='log in']")).click();
		System.out.println("Tittle of the page is: "+driver.getTitle());
		System.out.println("url of the page is: "+driver.getCurrentUrl());
		Thread.sleep(5000);
		driver.findElement(By.xpath("//i[@id='dropdown-icon']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-primary btn-logout']")).click();
				

	}

}
