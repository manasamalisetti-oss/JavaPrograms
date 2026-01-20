package com.EditBox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditBoxExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("LiveTech");
		
		WebElement password = driver.findElement(By.id("pass"));
		password.sendKeys("LiveTechpassword1234");
		
		String user = username.getAttribute("value");
		System.out.println(user);
		
		String pwd = password.getAttribute("value");
		System.out.println(pwd);
		
		WebElement forgot=driver.findElement(By.linkText("Forgotten password?"));
		String forget=forgot.getText();
		System.out.println(forget);
		
		String obj = username.getAttribute("id");
		System.out.println(obj);
		
		String obj2 = password.getAttribute("type");
		System.out.println(obj2);
		
		String obj3 =forgot.getAttribute("href");
		System.out.println(obj3);
	}

}
