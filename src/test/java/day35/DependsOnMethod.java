package day35;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethod 
{
	@Test(priority=0)
	void openapp()
	{
		System.out.println("open app testing...");
		Assert.assertTrue(true);
	}

	@Test(priority=1,dependsOnMethods={"openapp"})
	void login()
	{
		System.out.println("login testing...");
		Assert.assertTrue(true);
	}
	
	@Test(priority=3, dependsOnMethods={"login"})
	void search()
	{
		System.out.println("search testing...");
		Assert.assertTrue(false);
	}
	
	@Test(priority=4, dependsOnMethods={"search","login"})
	void advsearch()
	{
		System.out.println("advsearching testing...");
		Assert.assertTrue(true);
	}
	
	@Test(priority=5, dependsOnMethods={"login"})
	void logout()
	{
		System.out.println("logout testing...");
		Assert.assertTrue(true);
	}
}
