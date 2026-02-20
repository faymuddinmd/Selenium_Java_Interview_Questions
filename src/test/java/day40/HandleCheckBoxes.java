package day40;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBoxes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		List <WebElement> checkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		
		/*for( WebElement checkbox:checkboxes)
		{
			checkbox.click();
		}*/
		
		// total no of checkboxes - how many checkboxes want to select=starting index
		//7-3=4 (starting index)
		/*for(int i=4;i<=checkboxes.size();i++)
		{
			checkboxes.get(i).click();
		}*/
		//select first three checkboxes
		/*for(int i=0;i<=2;i++)
		{
			checkboxes.get(i).click();
		}*/
		
		//if selected the checkboxes then un select it
		
		for(int i =0;i<=3;i++)
		{
			checkboxes.get(i).click();
		}
		
		Thread.sleep(5000);
		
		for(WebElement checkbox: checkboxes)
		{
			if(checkbox.isSelected())
				checkbox.click();
		}
		

	}

}
