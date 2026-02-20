package day35;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAssertion {
	
	
	@Test
	void hardassertion()
	{
		System.out.println("testing.......!");
		System.out.println("testing.......!");
		System.out.println("testing.......!");
		System.out.println("testing.......!"); 
		
		Assert.assertEquals(1, 2);
		System.out.println("Hard testing is completed.......!");
	}

}
