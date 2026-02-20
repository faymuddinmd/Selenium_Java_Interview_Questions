package day35;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependentMethod {
	
	@Test (priority=1)
	void open()
	{
		Assert.assertTrue(true);
	}
	
	@Test (priority=2, dependsOnMethods= {"open"})
	void loginapp()
	{
		Assert.assertTrue(true);
	}
	
	@Test (priority=3,dependsOnMethods= {"loginapp"})
	void search()
	{
		Assert.assertTrue(false);
		
	}
	@Test (priority=4, dependsOnMethods= {"loginapp","search"})
	void AdvanceSearch()
	{
		Assert.assertTrue(true);
	}
	@Test (priority=5, dependsOnMethods= {"loginapp"})
	void logoutapp()
	{
		Assert.assertTrue(true);
	}

}
