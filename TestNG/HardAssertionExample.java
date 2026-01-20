package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionExample {

	int a=2;
	int b=3;
	@Test
	public void hardAssertionExample()
	{
		System.out.println("Hard Assertion test is successfull");
		Assert.assertEquals("a","b","Assertion is failure");
		System.out.println("Hard assertion test is unsuccessfull");
	}
}
