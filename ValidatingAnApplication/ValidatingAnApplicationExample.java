package com.ValidatingAnApplication;

import org.openqa.selenium.chrome.ChromeDriver;

public class ValidatingAnApplicationExample {

	public static void main(String[] args) {
		// Topic6
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.orangehrm.com/");
		driver.manage().window().maximize();
		String Expected_Title = "Mango";
		System.out.println(Expected_Title);
		String Actual_Title=driver.getTitle();
		System.out.println(Actual_Title);
		if(Expected_Title.equals(Actual_Title))
		{
			System.out.println("Both are equal in equals case");
		}
		else
		{
			System.out.println("Both are not equal in equals case");
		}
		if(Expected_Title.equalsIgnoreCase(Actual_Title))
		{
			System.out.println("Both are equal in equalsIgnoreCase");
		}
		else
		{
			System.out.println("Both are not equal in equalsIgnoreCase");
		}
		if(Actual_Title.contains(Expected_Title))
		{
			System.out.println("Contains pass");
		}
		else
		{
			System.out.println("Contains fail");
		}
	}

}
