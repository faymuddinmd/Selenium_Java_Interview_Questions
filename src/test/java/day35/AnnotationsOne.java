package day35;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/* 1) login @BeforeMethod
 * 2) search @Test
 * 3) logout @AfterMethod
 * 4) login @BeforeMethod
 * 5) advancesearch @Test
 * 6) logout @AfterMethod
 */
public class AnnotationsOne {
	@BeforeMethod
	void login()
	{
		System.out.println("This is login");
	}
	@Test(priority=0)
	void search()
	{
		System.out.println("This is search");
	}
	@AfterMethod
	void logout()
	{
		System.out.println("This is logout");
	}
	@Test(priority=-100)
	void advancesearch()
	{
		System.out.println("This is advancesearch");
	}
}
