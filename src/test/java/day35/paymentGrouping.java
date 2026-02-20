package day35;

import org.testng.annotations.Test;

public class paymentGrouping 
{
	@Test(priority=1, groups="functional")
	void paymentRupees()
	{
		System.out.println("payment in Rupees");
	}

	@Test(priority=2,groups="functional")
	void paymentDollars()
	{
		System.out.println("payment in Dollars");
	}

}
