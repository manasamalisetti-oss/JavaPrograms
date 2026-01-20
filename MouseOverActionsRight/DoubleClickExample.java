package com.MouseOverActionsRight;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3"); 
		driver.manage().window().maximize();
		driver.switchTo().frame("iframeResult");
		WebElement field1Element = driver.findElement(By.id("field1"));
		field1Element.clear();
		field1Element.sendKeys("Livetech");
		
		WebElement field2Element = driver.findElement(By.id("field2"));
		WebElement copyText = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		Actions action = new Actions(driver);
		action.moveToElement(copyText).doubleClick().build().perform();
	}

}
