package com.Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://facebook.com");
		driver.manage().window().maximize();
		//id
		//Method 1 - Sending direct text
		//driver.findElement(By.id("email")).sendKeys("Livetech");
		//driver.findElements(null)
		//Method 2 - Creation of an object
		//WebElement userName= driver.findElement(By.id("email"));
		//userName.sendKeys("Testing Tools");
		//Method 3 - Step by Step method
//		String userNameProperty = "Manual";
//		By userName = By.id("email"); 
//		WebElement user = driver.findElement(userName);
//		user.sendKeys(userNameProperty);
//		driver.findElement(By.id("pass")).sendKeys("Livetech123@gmail.com");
		
		//name
		//driver.findElement(By.name("email")).sendKeys("Livetech");
//		WebElement email=driver.findElement(By.name("email"));
//		email.sendKeys("Testing");
//		
//		WebElement password=driver.findElement(By.name("pass"));
//		password.sendKeys("Pass");
//		
//		WebElement login=driver.findElement(By.name("login"));
//		login.click();
		
		//inputtext _55r1 _6luy
//		WebElement user = driver.findElement(By.className("inputtext"));//the value after inputtext to be removed
//		user.sendKeys("Manual");
//		
//		WebElement pwd = driver.findElement(By.className("inputtext"));
//		pwd.sendKeys("pass"); //The value gets entered in username field along with value "Manual" as classname identifies the first locator
//		
		//linkText
//		driver.findElement(By.linkText("Forgotten password?")).click();
		
		//partialLinkText
		//driver.findElement(By.partialLinkText("Forgotten")).click();
		
		//tagName
		List<WebElement> list = driver.findElements(By.tagName("a"));
		System.out.println(list.size());
		
		//Xpath
		//Absolute Xpath starts from root element and copied from Inspect - Copy>Copy full Xpath
		
//		WebElement username = driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[1]/input"));
//		username.sendKeys("Live");
		
		//relative Xpath
		//Relative Xpath starts from any point and copied from Inspect - Copy>Copy Xpath
		
//		WebElement username2 = driver.findElement(By.xpath("//*[@id=\"email\"]"));
//		username2.sendKeys("Tech"); 
		
//		WebElement username3 = driver.findElement(By.xpath("//input[@id=\"email\"]"));
//		username3.sendKeys("Institute");
		
		//cssselector
//		WebElement cssselect = driver.findElement(By.cssSelector("#email"));
//		cssselect.sendKeys("CSSStylesheet");
		
		//Method2
//		WebElement cssselect2=driver.findElement(By.cssSelector("input[id='email']"));
//		cssselect2.sendKeys("Email");
		
		//Using a placeholder
		WebElement cssselect3=driver.findElement(By.cssSelector("input[placeholder=\"Email address or phone number\"]"));
		cssselect3.sendKeys("Placeholder");
	
	}

}
