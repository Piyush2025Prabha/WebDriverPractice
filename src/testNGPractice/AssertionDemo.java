package testNGPractice;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionDemo {
	@Test(priority = 2)
	public void verifyHardAssert() {
		
		Assert.assertEquals(5, 10);
		System.out.println("This will not execute after failure");
		
	}
	@Test(priority = 1)
	public void verifySoftAssert() {
		String S = "Hello";
		SoftAssert SA = new SoftAssert();
		
		SA.assertEquals(10, 10);
		SA.assertEquals("Hello", "Hi");
		SA.assertTrue(2>10, "Condition Failed");
		SA.assertTrue(S.contains("llo"), "Invalid String");
		System.out.println("Even after failures, this line executes");
		
		SA.assertAll();
	}

}
