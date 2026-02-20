package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class InnerFrames {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://ui.vision/demo/webtest/frames/");
		
		WebElement frm1= driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(frm1);// frame 1
		driver.findElement(By.xpath("//input[@type='text' and @name='mytext1']")).sendKeys("Hello world");
		
		driver.switchTo().defaultContent();  // switch to main page
		
		WebElement frm3 = driver.findElement(By.xpath("//frame [@src='frame_3.html']"));
	      driver.switchTo().frame(frm3);// frame 3
	      driver.findElement(By.xpath("//input [@name='mytext3']")).sendKeys("Hello Frame 3");
	      
	      driver.switchTo().frame(0);
	      driver.findElement(By.xpath("//div[@class='AB7Lab Id5V1']")).click();
	      
	      driver.switchTo().defaultContent(); // switch to main page not to frame 3
	      
	      WebElement frm4 = driver.findElement(By.xpath("//frame[@src='frame_4.html']"));
	      driver.switchTo().frame(frm4);//switch to frame 4
	      driver.findElement(By.xpath("//input[@name='mytext4']")).sendKeys("frame4");
	      

	}

}
