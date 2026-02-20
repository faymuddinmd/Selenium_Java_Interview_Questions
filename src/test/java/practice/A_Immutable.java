package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class A_Immutable {

	public static void main(String[] args) {

    String str ="Hello";
    str.concat(str);
    System.out.println(str);
    
    String Str1 = str.concat(str);
    System.out.println(Str1);
   
	}
}
