package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScripExecutor_scrolling_page {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = driver;
		/* 1) scroll down the page by pixcels
		js.executeScript("window.scrollBy(0,3000)", "");
		System.out.println(js.executeScript("return window.pageYOffset;"));*/
		
		/* 2) Scrolling down the page till the element is present
		WebElement img = driver.findElement(By.xpath("//img[@src='flags-normal/flag-of-India.png']"));
		js.executeScript("arguments[0].scrollIntoView();", img);
		System.out.println(js.executeScript("return window.pageYOffset;"));*/
		
		// scroll down to the end of the page
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		Thread.sleep(5000);
		// go back to initial position
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");

	}

}
