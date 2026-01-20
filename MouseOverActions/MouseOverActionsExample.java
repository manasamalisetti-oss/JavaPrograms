package com.MouseOverActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOverActionsExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("manasamalisetti@gmail.com");
		
		WebElement pass = driver.findElement(By.id("pass"));
		pass.sendKeys("Srikanth#124");
		Thread.sleep(3000);
		
//		driver.findElement(By.name("login")).click();
		
		driver.get("https://artoftesting.com/samplesiteforselenium");
		WebElement menu = driver.findElement(By.id("menu-item-97"));
		Actions action1 = new Actions(driver);
		action1.moveToElement(menu).build().perform();
		Thread.sleep(3000);
		
		WebElement menu2 = driver.findElement(By.id("menu-item-310"));
		menu2.click();
	}

}
