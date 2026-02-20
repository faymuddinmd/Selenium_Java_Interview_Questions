package day40;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckCondition {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		WebElement Newsletter_check= driver.findElement(By.xpath("//input[@id='Newsletter']"));
		System.out.println("status of Newsletter: "+Newsletter_check.isSelected());
		
		if(Newsletter_check.isSelected())
		{
			Newsletter_check.click();
		}
		System.out.println("status of Newsletter: "+Newsletter_check.isSelected());
		

	}

}
