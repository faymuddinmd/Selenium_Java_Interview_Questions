package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class temp {

	public static void main(String[] args) throws InterruptedException {

	      String str = "Welcome to Hyderabad";
	      int cnt=0;
	      char ch[] = str.toCharArray();
	      for(int i=0;i<str.length();i++)
	      {
	        for(int j=i+1;j<str.length();j++)
	        {
	          if(ch[i]==ch[j])
	          {
	            System.out.println("Duplicate char is: "+ch[j]);
	            cnt++;
	          }
	        }
	      }
	      System.out.println("Total count is: "+cnt);
	  }

}
