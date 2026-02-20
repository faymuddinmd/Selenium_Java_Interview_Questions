package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseSlider {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		
		Actions act = new Actions (driver);
		WebElement min_slide= driver.findElement(By.xpath("//span[@tabindex='0']"));
		
		System.out.println("Current location: "+min_slide.getLocation());// (59,250)
		act.dragAndDropBy(min_slide, 100, 250).perform();
		System.out.println("Current location: "+min_slide.getLocation());
		
		
	}

}
