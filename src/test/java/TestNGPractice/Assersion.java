package TestNGPractice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assersion 
{
	@Test
	void testing() 
	{
		
		String a ="Hello";
		String b="Hello";
		System.out.println("before logic");
		Assert.assertEquals(a, b,"If the values are not equal");
		System.out.println("after logic");
		
			
		
	}

}
