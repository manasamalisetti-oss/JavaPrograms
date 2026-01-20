package com.RadioButtons;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonsExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
//		driver.get("https://artoftesting.com/samplesiteforselenium");
//		driver.manage().window().maximize();
//		Thread.sleep(5000);
//		WebElement radion = driver.findElement(By.xpath("/html/body/div[2]/div/div/main/article/div/div/div[1]/p[2]"));
//		List<WebElement> radiolist = radion.findElements(By.name("gender"));
//		System.out.println(radiolist.size());
		
		driver.get("https://echoecho.com/htmlforms10.htm");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		WebElement radion = driver.findElement(By.xpath("/html/body/div[2]/table[9]/tbody/tr/td[4]/table/tbody/tr/td/div/span/form/table[3]/tbody/tr/td/table/tbody/tr/td"));
		List<WebElement> group1Elements = radion.findElements(By.name("group1"));
		System.out.println(group1Elements.size());
		
		for(int i=0;i<group1Elements.size();i++)
		{
			group1Elements.get(i).click();
			Thread.sleep(3000);
						
			for(int j=0;j<group1Elements.size();j++)
			{
				String obj=group1Elements.get(j).getAttribute("value")+" "+group1Elements.get(j).getAttribute("checked");
				System.out.println(obj);
			}
		}
		List<WebElement> group2Elements = radion.findElements(By.name("group2"));
		System.out.println(group2Elements.size());
		
		for(int i=0;i<group2Elements.size();i++)
		{
			group2Elements.get(i).click();
			Thread.sleep(3000);
						
			for(int j=0;j<group2Elements.size();j++)
			{
				String obj=group2Elements.get(j).getAttribute("value")+" "+group2Elements.get(j).getAttribute("checked");
				System.out.println(obj);
			}
		}
		
		
	}

}
