package practice;

import java.lang.reflect.Array;
import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AssignmentThree {

	public static void main(String[] args) {

    int arr[]= {1,2,3,4,5};
    int i=0, j=arr.length-1, temp;
    System.out.println("before: "+Arrays.toString(arr));
    while(i<j)
    {
    	temp=arr[i];
    	arr[i]=arr[j];
    	arr[j]=temp;
    	i++;
    	j--;
    }
    System.out.println("after: "+Arrays.toString(arr));
    
    
    
    

	}

}
