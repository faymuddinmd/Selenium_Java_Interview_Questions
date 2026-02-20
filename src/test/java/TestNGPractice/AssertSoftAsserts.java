package TestNGPractice;

import org.testng.annotations.Test;

public class AssertSoftAsserts 
{
	@Test(groups="Smoke")
	public void method1()
	{
		System.out.println("Testing Smoke....");
	}
	@Test(groups="Regression")
	public void method2_Regression()
	{
		System.out.println("Testing Regression....");
	}
	@Test(groups="Sanity")
	public void method3_Sanity()
	{
		System.out.println("Testing Sanity....");
	}
	@Test(groups="Adhoc")
	public void method4_Adhoc()
	{
		System.out.println("Testing Adhoc....");
	}

}
