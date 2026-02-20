package practice;

import java.util.List;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class No_links {

	public static void main(String[] args) {
      WebDriver driver = new ChromeDriver();
      driver.get("http://www.automationpractice.pl/index.php");
      driver.manage().window().maximize();
     List<WebElement> slides = driver.findElements(By.className("homeslider-description"));
     System.out.println("no of slide are: "+slides.size());
     List<WebElement> images=driver.findElements(By.tagName("img"));
     System.out.println("No of Images are: "+images.size());
     List<WebElement> linkss=driver.findElements(By.tagName("a"));
     System.out.println("Total links are: "+linkss.size());
     driver.quit();

	}

}
