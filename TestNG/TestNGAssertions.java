package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGAssertions {

	int Expected=5;
	int Actual=3;
	@Test
	public void assertionTest()
	{
		//Assert.assertEquals(Expected, Actual, "Both are same");
		Assert.assertNull(Actual,"Object is Null");
	}
}
