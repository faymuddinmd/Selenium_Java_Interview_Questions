package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseDoubleClickAction {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		WebElement frm1 = driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
		driver.switchTo().frame(frm1);
		WebElement text= driver.findElement(By.xpath("//input[@id='field1']"));
		text.clear();
		text.sendKeys("Events");
		WebElement button = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		
		Actions act = new Actions(driver);
		act.doubleClick(button).perform();
		WebElement f2=driver.findElement(By.xpath("//input[@id='field2']"));
		String copy = f2.getAttribute("value");
		System.out.println("Copy the text: "+copy);
		
		if(copy.equals("Events"))
		{
			System.out.println("Test pass");
		}
		else
		{
			System.out.println("Test fail");
		}

	}

}
