package practice;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		
		List <WebElement>link = driver.findElements(By.tagName("a"));
		System.out.println("no of links: "+link.size());
		
		int brokenlinks=0;
		
		for(WebElement linkele: link)
		{
			String hrefAttvalue = linkele.getAttribute("href");
			if (hrefAttvalue==null || hrefAttvalue.isEmpty())
			{
				System.out.println("href attribute value is empty");
				continue;
			}
			
			URL linkurl = new URL(hrefAttvalue);// converting from string to URL Format
			// sending request to server - open, connect
			HttpURLConnection conn= (HttpURLConnection) linkurl.openConnection();
			conn.connect();
			
			if(conn.getResponseCode()>=400)
			{
				System.out.println(linkele.getText()+"         "+"====>Broken link");
				brokenlinks++;
			}
			else
			{
				System.out.println(linkele.getText()+"         "+"====>is not a Broken link");
			}
			
		}
		
		System.out.println("total no of brokenlinks are: "+brokenlinks);
		

	}

}
