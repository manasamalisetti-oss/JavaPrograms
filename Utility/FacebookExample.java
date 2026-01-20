package com.Utility;

import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://facebook.com");
		driver.manage().window().maximize();
		//System.out.println("Testing is completed");
		Logs.info("Testing is not completed");
	}

}
