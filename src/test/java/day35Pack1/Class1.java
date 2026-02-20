package day35Pack1;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Class1 {
	
	@Test
	void abc()
	{
		System.out.println("class 1 abc method");
	}
	
	@BeforeTest
	void m1()
	{
		System.out.println("Before test....! ");
	}

}
