package com.DropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectionDropdownExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html"); //
		driver.manage().window().maximize();
		Thread.sleep(5000);
		WebElement ide = driver.findElement(By.id("ide"));
		Select ideName = new Select(ide);
		List<WebElement>ideNameOptions = ideName.getOptions();
		System.out.println(ideNameOptions.size());
		for(int i=0;i<ideNameOptions.size();i++)
		{
			System.out.println(ideNameOptions.get(i).getText());
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@");
		for(WebElement options:ideNameOptions)
		{
			System.out.println(options.getText());
		}
		ideName.selectByIndex(0);
		Thread.sleep(5000);
		ideName.selectByVisibleText("NetBeans");
		Thread.sleep(5000);
		ideName.selectByValue("vs");
		
		WebElement options = ideName.getFirstSelectedOption();
		System.out.println("The first selected option"+options.getText());
		
		List<WebElement> option1 = ideName.getAllSelectedOptions();
		for(WebElement allOptions:option1)
		{
			System.out.println("All selected options:"+allOptions.getText());
			
		}
		Thread.sleep(5000);
		ideName.deselectByIndex(0);
		ideName.deselectAll();
		ideName.deselectByValue("vs");
		
				
		
	}
}
