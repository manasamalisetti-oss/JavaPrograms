package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GmailMain extends GmailBaseTest{
	@Test
	public void FacebookLoginTest()
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.gmail.com/");
		driver.manage().window().maximize();
		WebElement username = driver.findElement(By.id("identifierId"));
		username.sendKeys("manasamalisetti@gmail.com");
		
		WebElement Nextclick = driver.findElement(By.xpath("/html/body/div[2]/div[1]/div[1]/div[2]/c-wiz/main/div[3]/div/div[1]/div/div/button/span"));
		Nextclick.click();
	}
	
	
}
