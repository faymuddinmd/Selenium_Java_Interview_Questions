package DynamicWebElements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AutomationTestingAutoSearch {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("selenium");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='wikipedia-search-result-link']/a")));
		List<WebElement>list=driver.findElements(By.id("wikipedia-search-result-link"));
		System.out.println("list size is : "+list.size());
		String originalWindow = driver.getWindowHandle();
		for(WebElement element : list)
		{
		System.out.println(" Link text : "+element.getText());
		if(element.getText().contains("Selenium"))
		{
			element.click();
			break;
		}
		}
		
		 wait.until(driver1 -> driver1.getWindowHandles().size() > 1);

	        for (String windowHandle : driver.getWindowHandles()) {
	            if (!windowHandle.equals(originalWindow)) {
	                driver.switchTo().window(windowHandle);
	                break;
	            }
	        }

	        // Now driver is in the new tab, you can add additional actions here
	        System.out.println("Title of new tab: " + driver.getTitle());

	}

}
