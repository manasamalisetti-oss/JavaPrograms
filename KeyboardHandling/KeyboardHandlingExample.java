package com.KeyboardHandling;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardHandlingExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/text-box"); 
		driver.manage().window().maximize();
		Thread.sleep(5000);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,300)"," ");
		
		WebElement username = driver.findElement(By.id("userName"));
		username.sendKeys("Livetech");
		
		WebElement email = driver.findElement(By.id("userEmail"));
		email.sendKeys("livetech123@gmail.com");
		
		WebElement currentAddress = driver.findElement(By.id("currentAddress"));
		currentAddress.sendKeys("Ameerpet,Hyderabad");
		
		Actions action=new Actions(driver);
		action.keyDown(Keys.CONTROL);
		action.sendKeys("a");
		action.perform();
		action.keyUp(Keys.CONTROL);
		action.perform();
		
		action.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
		
		WebElement permanentAddress = driver.findElement(By.id("permanentAddress"));
		
		action.sendKeys(Keys.TAB).perform();
		action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
		//permanentAddress.sendKeys("Ameerpet");
		
		
	}

}
