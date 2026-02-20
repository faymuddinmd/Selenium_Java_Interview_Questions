package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String actual = driver.getTitle();
		String expected = "OrangeHRM123";
		System.out.println("Current url: "+driver.getCurrentUrl());
		if(actual.equals(expected))
			System.out.println("Test Pass");
		else
			System.out.println("Test Fail");
		driver.quit();

	}

}
