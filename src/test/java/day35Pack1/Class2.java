package day35Pack1;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Class2 {

	@Test
	void xyz()
	{
		System.out.println("class 2 xyz method");
	}
	
	@AfterTest
	void m2()
	{
		System.out.println("After test....! ");
	}
}
