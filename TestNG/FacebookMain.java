package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;


public class FacebookMain extends FacebookBaseTest {
	@Test
	public void FacebookLoginTest()
	{
		WebElement username=driver.findElement(By.id("email"));	
		username.sendKeys("livetech");
		
		WebElement password=driver.findElement(By.id("pass"));
		password.sendKeys("live123");
		
		driver.findElement(By.name("login")).click();
	}
	
	
	
}
