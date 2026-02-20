package Tables;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		//driver.manage().window().maximize();
		// no of rows
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		//System.out.println("No of Rows: "+rows);
		// no of columns
		int columns= driver.findElements(By.xpath("//table[@name='BookTable']//tr[1]//th")).size();
		//System.out.println("no of Columns: "+columns);
		// Read data from specific row and column
		String specific = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td")).getText();
		//System.out.println("Text is: "+specific);
		/*for(int r=2;r<=rows;r++)
		{
			for(int c=1;c<=columns;c++)
			{
				String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.println(value+"\t");
			}
			System.out.println();
		}*/
		//Display the authorName which are only with Mukesh name
		/*for(int r=2;r<=rows;r++)
		{
			String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			//System.out.println(value);
			if(value.equals("Mukesh"))
			{
				String AuthorName=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
				System.out.println(AuthorName+"\t"+value);
			}
			
		}*/
		// add the column 4 from static method
		int total=0;
		for(int r=2;r<=rows;r++)
		{
			String price=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
			total = total+Integer.parseInt(price);
			
		}
		System.out.println("total Price count is: "+total);
		driver.close();

	}

}
