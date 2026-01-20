package com.Scrolldowns;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDownExamples {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/"); 
		driver.manage().window().maximize();
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		//scenario 1
		//js.executeScript("window.scrollBy(0,200)"," ");
		//scenario 2
		//WebElement dropdown=driver.findElement(By.linkText("Dropdown"));
		//js.executeScript("arguments[0].scrollIntoView();", dropdown);
		//scenario 3
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)"); 
	}

}
