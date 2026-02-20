package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Max_Min_Window {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		WebElement logo = driver.findElement(By.xpath("//img[@src='/web/images/ohrm_branding.png?v=1689053487449']"));
		System.out.println("location after max window: "+logo.getLocation());//(476,96)
		
		driver.manage().window().minimize();
		System.out.println("location after min window: "+logo.getLocation());//(276,95)
		
		driver.manage().window().fullscreen();
		System.out.println("location for full screen window: "+logo.getLocation());//(476,121)
		
		// setting window location as per my convinence
		
		Point pt = new Point(100 , 100);
		driver.manage().window().setPosition(pt);
		System.out.println("location as per convinence screen window: "+logo.getLocation());//(476,121)
		
		
		
		

	}

}
