package day40;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String str1 = driver.getTitle();
		String str = driver.getCurrentUrl();
		System.out.println("Title Page: "+str1+ "\n Current url: "+str);
		/* method for Get window handle
		String str2=driver.getWindowHandle();
		System.out.println(str2);*/
		Thread.sleep(1000);
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		Set<String>str2=driver.getWindowHandles();
		System.out.println(str2);
		driver.quit(); //current window

	}

}
