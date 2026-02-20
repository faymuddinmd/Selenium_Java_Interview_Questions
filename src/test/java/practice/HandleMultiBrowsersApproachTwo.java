package practice;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleMultiBrowsersApproachTwo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();
		
		//Set <String> ids = driver.getWindowHandles();
		Set <String> windids = driver.getWindowHandles();
		// Approach 2
		for(String windowids:windids)
		{
			String title = driver.switchTo().window(windowids).getTitle();
			if(title.equals("OrangeHRM HR Software | Free & Open Source HR Software | HRMS | HRIS | OrangeHRM"))
			{
				driver.findElement(By.xpath("//input[@name='EmailHomePage']")).sendKeys("text@gmail.com");
				driver.findElement(By.xpath("//input[@type='submit']")).click();
			}
		}
		
		// closing specific browser windows based on choice
		// 1-x 2-y 3=z 4-a 5-b
		/*for(String windowids:windids)
		{
			String title = driver.switchTo().window(windowids).getTitle();
			if(title.equals("x") || title.equals("y")|| title.equals("z"))
			{
			         driver.close();
			}
		}*/
		
		// closing child window
		for(String windowids:windids)
		{
			String title = driver.switchTo().window(windowids).getTitle();
			if(title.equals("OrangeHRM HR Software | Free & Open Source HR Software | HRMS | HRIS | OrangeHRM"))
			{
				driver.close();
			}
		}
		
	}

}
