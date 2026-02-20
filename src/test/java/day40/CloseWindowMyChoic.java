package day40;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseWindowMyChoic {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		Set<String> webelement = driver.getWindowHandles();
		for(String windID: webelement)
		{
			String title = driver.switchTo().window(windID).getTitle();
			if(title.equals("Human Resources Management Software | OrangeHRM"))
			{
				driver.close();
			}
				System.out.println(title);
		}

	}

}
