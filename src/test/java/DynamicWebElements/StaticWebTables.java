package DynamicWebElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTables {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://cosmocode.io/automation-practice-webtable/#google_vignette");
		driver.manage().window().maximize();
		// no of rows
		int rows=driver.findElements(By.xpath("//table[@id='countries']//tr")).size();
		System.out.println("No of Rows: "+rows);
		// no of columns
		int columns = driver.findElements(By.xpath("//table[@id='countries']//tr[1]//h3")).size();
		System.out.println("No of Columns : "+columns);
		// find the specific element from table
		String lang =driver.findElement(By.xpath("//table[@id='countries']//tr[10]//td[5]")).getText();
		System.out.println(lang);
		
		// print entire table
		/*for(int i=2;i<=rows;i++)
		{
			for(int j=2;j<=columns;j++)
			{
				String value = driver.findElement(By.xpath("//table[@id='countries']//tr["+i+"]//td["+j+"]")).getText();
				System.out.print(value+"\t");
				
			}
			System.out.println();
		}*/
		
		// print primary language - English
		for(int i=2;i<=rows;i++)
		{
			String Primary = driver.findElement(By.xpath("//table[@id='countries']//tr["+i+"]//td[5]")).getText();
			if(Primary.equals("English"))
			{
				String country = driver.findElement(By.xpath("//table[@id='countries']//tr["+i+"]//td[2]")).getText();
				System.out.println(Primary+"\t"+country);
			}
			
		}

	}

}
