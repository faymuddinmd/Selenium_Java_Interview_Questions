package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseDragDrop {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		
		Actions act = new Actions (driver);
		
		WebElement washington = driver.findElement(By.xpath(" //div[@id='box3']"));
		WebElement usa = driver.findElement(By.xpath(" //div[@id='box103']"));
		
		act.dragAndDrop(washington, usa).perform();
		
		WebElement rome = driver.findElement(By.xpath(" //div[@id='box6']"));
		WebElement denmark = driver.findElement(By.xpath(" //div[@id='box104']"));
		
		act.dragAndDrop(rome, denmark).perform();
		

	}

}
