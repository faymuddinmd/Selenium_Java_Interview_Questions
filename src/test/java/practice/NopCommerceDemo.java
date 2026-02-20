package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NopCommerceDemo {
	
	/* login with url https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F
	 * enter username: admin@yourstore.com
       password: admin
	 */

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		WebElement text= driver.findElement(By.name("Email"));
		text.clear();
		text.sendKeys("admin@yourstore.com");
		WebElement password=driver.findElement(By.name("Password"));
		password.clear();
		password.sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Log in']")).click();
		Thread.sleep(5000);
		String actual_value="";
		try {
			actual_value=driver.findElement(By.xpath("//h1[normalize-space()='Dashboard']")).getText();
		}
		catch(NoSuchElementException e)
		{
			actual_value="";
		}
		String expect_value="Dashboard";
		if(actual_value.equals(expect_value))
		{
			System.out.println("Test Pass");
		}
		else
		{
			System.out.println("Test Fail");
		}
		

	}

}
