package com.DropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownsExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html"); //
		driver.manage().window().maximize();
		Thread.sleep(5000);
		WebElement course = driver.findElement(By.id("course"));
		Select courseName = new Select(course);
		List<WebElement>courseNameOptions = courseName.getOptions();
		System.out.println(courseNameOptions.size());
		for(int i=0;i<courseNameOptions.size();i++)
		{
			System.out.println(courseNameOptions.get(i).getText());
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@");
		for(WebElement options:courseNameOptions)
		{
			System.out.println(options.getText());
		}
		courseName.selectByIndex(0);
		Thread.sleep(5000);
		courseName.selectByVisibleText("Dot Net");
		Thread.sleep(5000);
		courseName.selectByValue("js");
		
		WebElement options = courseName.getFirstSelectedOption();
		System.out.println("The first selected option"+options.getText());
		
		List<WebElement> option1 = courseName.getAllSelectedOptions();
		for(WebElement allOptions:option1)
		{
			System.out.println("All selected options:"+allOptions.getText());
			
		}
		courseName.deselectByIndex(0);
		courseName.deselectAll();
		courseName.deselectByValue("js");
		
				
		
	}
}
