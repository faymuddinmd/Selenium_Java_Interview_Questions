package practice;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class test {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();
		
		Set <String> ids = driver.getWindowHandles();
		List<String> WindowIds = new ArrayList(ids);
		String parentid = WindowIds.get(0);
		String childid = WindowIds.get(1);
		
		driver.switchTo().window(childid);
		driver.findElement(By.xpath("//button[text()='Book a Free Demo']")).click();
		
		driver.switchTo().window(parentid);
		driver.findElement(By.xpath("//p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']")).click();

	}

}
