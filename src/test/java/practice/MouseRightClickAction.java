package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseRightClickAction {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		WebElement button = driver.findElement(By.xpath(" //span[text()='right click me']"));
		
		Actions act = new Actions(driver);
		act.contextClick(button).perform();
		driver.findElement(By.xpath("//span[text()='Copy']")).click();
		
		Thread.sleep(500);
		driver.switchTo().alert().accept();
		

	}

}
