package java_practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class No_Links {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://app-stg.bestcase.com/Account/login/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@placeholder='Email Address']")).sendKeys("faymuddin.mohammed@stretto.com");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("password123");
		driver.findElement(By.xpath("//button[text()='Log In']")).click();
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("No of Links are: "+links.size());
		System.out.println("Tittle is: "+driver.getTitle());
		WebElement text = driver.findElement(By.xpath("//h1[@id='greetingText']"));
		System.out.println("logo is: "+text.getText());
		Thread.sleep(5000);
		driver.findElement(By.xpath("//i[@id='dropdown-icon']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-primary btn-logout']")).click();
		
		

	}

}
