package day40;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandless {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		Set <String> webelement = driver.getWindowHandles();
		/*//Approach 1 is for only two windows
		List<String> windowList = new ArrayList(webelement);
		String parentId = windowList.get(0);
		String childId = windowList.get(1);
		// parent window 
		System.out.println(driver.getTitle());
		driver.switchTo().window(childId);
		// child window
		System.out.println(driver.getTitle());
		driver.switchTo().window(parentId);
		// switch back to parent id
		System.out.println(driver.getTitle());*/
		
		// Approach 2
		for(String windID: webelement)
		{
			driver.switchTo().window(windID);
			System.out.println(driver.getCurrentUrl());
		}
		

	}

}
