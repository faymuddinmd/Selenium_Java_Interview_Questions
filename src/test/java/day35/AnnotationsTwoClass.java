package day35;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
/* 1) Login -- @BeforeClass
 * 2) Search -- @Test
 * 3) AdvanceSearch @Test
 * 4) Logout -- @AfterClass
 * Note BeforeClass and AfterClass will execute only one time.
 */
public class AnnotationsTwoClass {
	@BeforeClass
	void login()
	{
		System.out.println("this is login method");
	}
	@Test
	void search()
	{
		System.out.println("this is Search method");
	}
	@Test
	void advancesearch()
	{
		System.out.println("this is AdvanceSearch method");
	}
	@AfterClass
	void logout()
	{
		System.out.println("this is logout method");
	}
}
