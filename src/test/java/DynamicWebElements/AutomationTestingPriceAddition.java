package DynamicWebElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomationTestingPriceAddition {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		float price=0;
		int row = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		int colm= driver.findElements(By.xpath("//table[@name='BookTable']//tr//th")).size();
		for(int i=2;i<=row;i++)
		{
			String str = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]//td[4]")).getText();
			
			float sum=Float.parseFloat(str);
			price=price+sum;
		}
		
		System.out.println("Total price of table is : "+price);

	}

}
