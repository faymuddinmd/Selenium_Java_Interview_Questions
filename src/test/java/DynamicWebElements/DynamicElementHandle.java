package DynamicWebElements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicElementHandle {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/dynamic-table");
		List <WebElement> rows=driver.findElements(By.xpath("//table[@class='table table-striped']/tbody/tr"));
		System.out.println("no of rows are :"+rows.size());
		
		for(int r =1;r<=rows.size();r++)
		{
			WebElement name =driver.findElement(By.xpath("//table[@class='table table-striped']//tbody//tr["+r+"]//td[1]"));
			if(name.getText().equals("Chrome"))
			{
				String cpu=driver.findElement(By.xpath(" //td[text()='Chrome']//following-sibling::*[contains(text(),'%')]")).getText();
				String result = driver.findElement(By.xpath("//p[@id='chrome-cpu']")).getText();
				if(result.contains(cpu))
					System.out.println("cpu load is matches");
				else
					System.out.println("cpu load not matching");
			}
			break;
		}
		

	}

}
