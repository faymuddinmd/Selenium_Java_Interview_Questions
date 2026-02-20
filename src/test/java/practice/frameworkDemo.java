package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class frameworkDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.selenium.dev/selenium/docs/api/java/index.html?overview-summary.html");
		driver.switchTo().frame("packageListFrame");// frame1
		driver.findElement(By.xpath("//a[@target='packageFrame']")).click();
		driver.switchTo().defaultContent();// switch back to main page
		driver.switchTo().frame("packageFrame"); // frame2
		driver.findElement(By.xpath("//span[text()='WebDriver']")).click();
		driver.switchTo().defaultContent(); // switch back to main page
		driver.switchTo().frame("classFrame");// frame3
		driver.findElement(By.xpath("//span[text()='WebDriver']")).click();
		driver.switchTo().defaultContent(); // switch back to main page

	}

}
