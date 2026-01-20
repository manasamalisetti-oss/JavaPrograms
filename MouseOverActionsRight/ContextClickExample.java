package com.MouseOverActionsRight;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ContextClickExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html"); 
		driver.manage().window().maximize();
		WebElement rightClick = driver.findElement(By.xpath("//span[text()='right click me']"));
		Actions action=new Actions(driver);
		action.moveToElement(rightClick).contextClick().build().perform();
		WebElement copyText=driver.findElement(By.xpath("//span[text()='Copy']"));
		copyText.click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
	}

}
