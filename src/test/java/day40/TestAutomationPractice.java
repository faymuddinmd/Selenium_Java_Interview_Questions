package day40;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestAutomationPractice {

	public static void main(String[] args) {

    WebDriver driver = new ChromeDriver();
    driver.get("https://testautomationpractice.blogspot.com/");
    driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Faymuddin");
    driver.findElement(By.xpath("//input[@id='email']")).sendKeys("testing@gmail.com");
    driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("900224593");
    driver.findElement(By.xpath("//textarea[@id='textarea']")).sendKeys("11-507-201 Clean city");
    driver.findElement(By.xpath("//input[@id='male']")).click();
    
    List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox' and contains(@id, 'day')]"));

    for (WebElement checkbox : checkboxes) {
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    // Print checkbox states
    for (WebElement checkbox : checkboxes) {
        System.out.println("Checkbox " + checkbox.getAttribute("value") + " is selected: " + checkbox.isSelected());
    }

    // Submit the form
    driver.findElement(By.xpath("//button[@class='submit-btn']")).click();

	}
}
