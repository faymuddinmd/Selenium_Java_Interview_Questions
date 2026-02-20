package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {

	public static void main(String[] args) {

    WebDriver driver = new ChromeDriver();
    driver.get("http://192.168.1.23/");
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.findElement(By.xpath("//input[@placeholder ='Enter your email']")).sendKeys("pradeep.c@smartdataglobal.in");
    driver.findElement(By.xpath("//input[@placeholder ='Enter your password']")).sendKeys("P@ssw0rd");
    driver.findElement(By.xpath("//button[text()='Login']")).click();
    

	}

}
