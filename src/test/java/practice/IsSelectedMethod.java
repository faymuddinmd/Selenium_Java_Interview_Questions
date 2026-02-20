package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelectedMethod {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
		driver.manage().window().maximize();
		WebElement value = driver.findElement(By.xpath("//input[@type='radio'and @value='M']"));
		  boolean flag =value.isSelected();
		System.out.println("before selection: "+flag);
		 value.click();
		 flag =value.isSelected();
		System.out.println("After selection: "+flag);
		driver.close();
		

	}

}
