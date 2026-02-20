package day36;

import org.testng.annotations.Test;

/*
 * loginByEmail - sanity & regression
 * loginByfacebook - sanity
 * loginBytwitter - sanity
 * 
 * signupbyemail - sanity & regression
 * signupbyfacebook - regression
 * signupbytwitter - regression
 * 
 * paymentinrupees - sanity & regression
 * paymentindollar- sanity
 * paymentReturnbyBank - regression
 */

public class GroupingConcept {
	@Test(priority=1, groups={"sanity","regression"})
	void loginByEmail()
	{
		System.out.println("testing login by Email");
	}
	@Test(priority=2, groups= {"sanity"})
	void loginByfacebook()
	{
		System.out.println("testing login by facebook");
	}
	@Test(priority=3, groups= {"sanity"})
	void loginBytwitter()
	{
		System.out.println("testing login by twitter");
	}
	@Test(priority=4, groups= {"sanity","regression"})
	void signupbyemail()
	{
		System.out.println("testing signup by Email");
	}
	@Test(priority=5, groups= {"regression"})
	void signupbyfacebook()
	{
		System.out.println("testing signup by facebook");
	}
	@Test(priority=6, groups= {"regression"})
	void signupbytwitter()
	{
		System.out.println("testing signup by twitter");
	}
	@Test(priority=7, groups= {"sanity", "regression"})
	void paymentinrupees()
	{
		System.out.println("testing payment in Rupees");
	}
	@Test(priority=8, groups= {"sanity"})
	void paymentindollars()
	{
		System.out.println("testing payment in Dollars");
	}
	@Test(priority=9, groups= {"regression"})
	void paymentReturninBank()
	{
		System.out.println("testing Return in Bank");
	}
}
