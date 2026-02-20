package practice;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampleTest {

	public static void main(String[] args) {

    WebDriver driver = new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.get("http://www.deadlinkcity.com/");
    driver.manage().window().maximize();
    List<WebElement>Link=driver.findElements(By.tagName("a"));
    System.out.println("Total links are : "+Link.size());
    int brokenlinkscnt=0;
    for(WebElement linkhref : Link)
    {
    	String url = linkhref.getAttribute("href");
    	
    	if(url==null || url.isEmpty())
    	{
    		System.out.println("skipped Empty references: "+linkhref.getText());
    		continue;
    	}
    	try
    	{
    		if(isBrokenLink(url))
    		{
    			System.out.println("Broken Link"+linkhref.getText()+"->"+url);
    			brokenlinkscnt++;
    		}
    		else
    		{
    			System.out.println("Working links "+linkhref.getText()+"->"+url);
    		}
    	}catch(Exception e)
    	{
    		System.out.println("Error could not find"+url+"-"+e.getMessage());
    	}
    
    }
    System.out.println("Total Broken Links are: "+brokenlinkscnt);
    
	}
	private static boolean isBrokenLink(String urlString) throws IOException
	{
		try
		{
		URL url = new URL(urlString);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		connection.setRequestMethod("HEAD");
		connection.setConnectTimeout(5000);
		connection.connect();
		int responseCode = connection.getResponseCode();
		connection.disconnect();
		return responseCode>=400;
		}catch(IOException e)
		{
			return true;
		}
	}
    
}
