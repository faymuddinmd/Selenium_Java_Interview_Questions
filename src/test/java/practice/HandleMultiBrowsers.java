package practice;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleMultiBrowsers {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();
		
		//How to capture windowIds
		Set <String> windids = driver.getWindowHandles();
		List <String> windowids = new ArrayList(windids);// Converted Set ---> List
		String parentid = windowids.get(0);
		String childid = windowids.get(1);
		
		driver.switchTo().window(childid);// swithc to child window
		driver.findElement(By.xpath("//input[@name='EmailHomePage']")).sendKeys("text@gmail.com");
		driver.findElement(By.xpath("//input[@name='action_request']")).click();
		
		driver.switchTo().window(parentid);// switch to Parent window
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		

	}

}
