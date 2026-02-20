package java_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddEvent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://app-stg.bestcase.com/Account/login/login");
		driver.manage().window().maximize();
		
		WebElement usernameInput = driver.findElement(By.xpath("//input[@placeholder='Email Address']"));
        WebElement passwordInput = driver.findElement(By.xpath("//input[@placeholder='Password']"));
        WebElement loginButton = driver.findElement(By.xpath("//button[text()='Log In']"));
        
        usernameInput.sendKeys("faymuddin.mohammed@stretto.com");
        passwordInput.sendKeys("Password123@");
        loginButton.click();
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        WebElement calendarLink = driver.findElement(By.xpath("//span[@class='align-self-center']"));
        calendarLink.click();
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        WebElement addEventOption = driver.findElement(By.xpath("//button[text()='Add Event']"));
        addEventOption.click();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        WebElement titleField = driver.findElement(By.xpath("//input[@placeholder='Title']"));
        titleField.sendKeys("Event");
        
        WebElement saveButton = driver.findElement(By.xpath("//button[text()='Save']"));
        saveButton.click();
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String currentURL = driver.getCurrentUrl();
        if (currentURL.contains("calendar")) {
            System.out.println("Event created successfully.");
        } else {
            System.out.println("Failed to create event.");
        }
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        driver.quit();



	}

}
