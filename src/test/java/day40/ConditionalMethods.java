package day40;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();
		//WebElement logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		//System.out.println("Display status logo: "+logo.isDisplayed());
		WebElement male_rd=driver.findElement(By.xpath("//input[@id='gender-male']"));
		WebElement female_rd=driver.findElement(By.xpath("//input[@id='gender-female']"));
		System.out.println("status Before Selecting....");
		System.out.println("Male Status: "+male_rd.isSelected());
		System.out.println("Female Status: "+female_rd.isSelected());
		
		male_rd.click();
		
		System.out.println("status After Selecting....");
		System.out.println("Male Status: "+male_rd.isSelected());
		System.out.println("Female Status: "+female_rd.isSelected());
		
		
	}

}
