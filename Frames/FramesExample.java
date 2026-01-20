package com.Frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FramesExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/"); 
		driver.manage().window().maximize();
		Thread.sleep(5000);
		WebElement frameProperty = driver.findElement(By.className("demo-frame"));
		driver.switchTo().frame(frameProperty);
		WebElement drag = driver.findElement(By.id("draggable"));
		System.out.println(drag.getText());
		
		WebElement drop = driver.findElement(By.id("droppable"));
		System.out.println(drop.getText());
		
		Actions action = new Actions(driver);
		action.dragAndDrop(drag, drop).build().perform();
		driver.switchTo().defaultContent();
		
		driver.findElement(By.linkText("Resizable")).click();
	}

}
