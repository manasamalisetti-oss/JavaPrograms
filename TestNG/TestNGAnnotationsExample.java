package com.TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotationsExample {

	@Test
	public void test()
	{
		System.out.println("This is the test case");
	}
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("This will execute before every method");
	}
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("This will execute after every method");
	}
	@BeforeClass
	public void beforeClass()
	{
		System.out.println("This will execute before every class");
	}
	@AfterClass
	public void afterClass()
	{
		System.out.println("This will execute after every class");
	}
	@BeforeTest
	public void beforeTest()
	{
		System.out.println("This will execute before every test");
	}
	@AfterTest
	public void afterTest()
	{
		System.out.println("This will execute after every Test");
	}
	@BeforeSuite
	public void beforeSuite()
	{
		System.out.println("This will execute before every Suite");
	}
	@AfterSuite
	public void afterSuite()
	{
		System.out.println("This will execute after every Suite");
	}
}
