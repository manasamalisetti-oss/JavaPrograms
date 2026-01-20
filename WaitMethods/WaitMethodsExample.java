package com.WaitMethods;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitMethodsExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("manasamalisetti@gmail.com");
		
		WebElement pass = driver.findElement(By.id("pass"));
		pass.sendKeys("Srikanth#124");
		Thread.sleep(3000);
		
		//driver.findElement(By.name("login")).click();
		
		//driver.findElement(By.id(null))
		//Explicit wait
		By logOutproperty =By.linkText("login");
		WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(logOutproperty));
		WebElement logOut=driver.findElement(logOutproperty);
		logOut.click();
		
		//Fluent Wait
		FluentWait<WebDriver> wait2=new FluentWait<WebDriver>(driver);
		wait2.withTimeout(Duration.ofSeconds(30));
		wait2.pollingEvery(Duration.ofSeconds(5));
		wait2.ignoring(NoSuchElementException.class);
		wait2.until(ExpectedConditions.visibilityOfElementLocated(logOutproperty));
		WebElement logOut2=driver.findElement(logOutproperty);
		logOut2.click();
		
		
	}

}
