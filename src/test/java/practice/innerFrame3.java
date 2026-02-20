package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class innerFrame3 {

	public static void main(String[] args) {

      WebDriver driver = new ChromeDriver();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      driver.get("https://ui.vision/demo/webtest/frames/");
      WebElement frm3 = driver.findElement(By.xpath("//frame [@src='frame_3.html']"));
      driver.switchTo().frame(frm3);
      driver.findElement(By.xpath("//input [@name='mytext3']")).sendKeys("Hello Frame 3");

	}

}
