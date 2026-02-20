package day35;

import org.testng.annotations.Test;
import org.testng.Assert;


public class LoginGrouping 
{
	@Test(priority=0,groups={"sanity","functional"})
	void logingmail()
	{
		System.out.println("login with gmail");
	}
	
	@Test (priority=0, groups={"sanity","functional"})
	void loginyahoo()
	{
		System.out.println("login with gmail");
	}
	
	@Test (priority=0, groups={"sanity","functional"})
	void loginhotmail()
	{
		System.out.println("login with gmail");
	}

}
