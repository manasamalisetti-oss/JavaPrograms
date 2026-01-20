package com.VisibilityOfAnApplication;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VisibilityExample {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		WebElement username = driver.findElement(By.id("logo"));
		Boolean bool=username.isDisplayed();
		System.out.println(bool);
		//username.sendKeys("Livetech");
		
		WebElement password = driver.findElement(By.id("password"));
		Boolean bool2 = password.isEnabled();
		System.out.println(bool2);
		password.sendKeys("Institute");
		
		WebElement remember = driver.findElement(By.id("rememberUn"));
		Boolean selected = remember.isSelected();
		System.out.println(selected);
		Thread.sleep(3000);
		remember.click();
		Boolean selected2 = remember.isSelected();
		System.out.println(selected2);
		Thread.sleep(3000);
		
	}

}
