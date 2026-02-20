package day35;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionDemo {
	@Test
	void testDemo()
	{
		String exp_res ="HelloWorld";
		String act_res ="HelloWorld";
		//Assert.assertEquals(exp_res, act_res);
		if(exp_res.equals(act_res))
		{
			Assert.assertTrue(true);
		}
		else
		{
			Assert.assertTrue(false);
		}
		
	}

}
