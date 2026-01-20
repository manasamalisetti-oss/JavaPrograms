package com.BrowserInteractionCommands;

import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserInteractionCommandsExample {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		//get
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		//maximize
		driver.manage().window().maximize();
		//getTitle()
		String title = driver.getTitle();
		System.out.println(title);
		//getCurrenturl()
		String url = driver.getCurrentUrl();
		System.out.println(url);
		//getPageSource()
		String code = driver.getPageSource();
		System.out.println(code);
		Thread.sleep(3000);
		//navigate().to()
		driver.navigate().to("https://www.flipkart.com/");
		//navigate().back()
		driver.navigate().back();
		Thread.sleep(3000);
		//navigate().forward()
		driver.navigate().forward();
		Thread.sleep(3000);
		//navigate().refresh()
		driver.navigate().refresh();
		//driver.close()
		driver.close();
	}

}
