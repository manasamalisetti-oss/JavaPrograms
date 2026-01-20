package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethodExample {

		@Test
		public void test1()
		{
			System.out.println("Test1 is successfull");
			Assert.fail("Login is unsuccessfull");
		}
		@Test(dependsOnMethods="test1")
		public void test2()
		{
			System.out.println("Test2 is successfull");
		}
		@Test(dependsOnMethods="test2")
		public void test3()
		{
			System.out.println("Test3 is successfull");
		}
	
	
}
