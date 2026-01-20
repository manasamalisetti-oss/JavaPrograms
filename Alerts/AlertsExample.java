package com.Alerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/"); 
		driver.manage().window().maximize();
		Thread.sleep(5000);
		WebElement alert1=driver.findElement(By.id("alert1"));
		alert1.click();
		Thread.sleep(5000);
		Alert alertmessage = driver.switchTo().alert();
//		alertmessage.accept();
//		alertmessage.dismiss();
		String obj=alertmessage.getText();
		System.out.println(obj);
	}

}
