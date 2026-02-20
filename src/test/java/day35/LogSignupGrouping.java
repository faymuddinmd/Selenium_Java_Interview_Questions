package day35;

import org.testng.annotations.Test;

public class LogSignupGrouping 
{
	@Test (priority=1,groups={"functional","regression"})
	void signupbygmail()
	{
      System.out.println("signup with signup by gmail.com");

		
	}
	
	@Test(priority=2, groups={"functional","regression"})
	void signupbyfacebook()
	{
		System.out.println("signup with signup by facebook");
	}
	
	@Test(priority =3, groups={"functional","regression"})
	void signupbyhotmail()
	{
      System.out.println("signup with signup by hotmail");	
	}

}
