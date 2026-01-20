package com.AutoIT;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoITExample {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		WebElement username = driver.findElement(By.name("username"));
		username.sendKeys("Admin");
		
		WebElement pass = driver.findElement(By.name("password"));
		pass.sendKeys("admin123");
		
		driver.findElement(By.className("orangehrm-login-button")).click();
		
		driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a")).click();
		
		driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/header/div[2]/nav/ul/li[3]/a")).click();
		
		WebElement firstName=driver.findElement(By.name("firstName"));
		firstName.sendKeys("Manasa");
		
		WebElement lastName=driver.findElement(By.name("lastName"));
		lastName.sendKeys("Malisetti");
		
		driver.findElement(By.xpath("//html/body/div/div[1]/div[2]/div[2]/div/div/form/div[1]/div[1]/div/div[2]/div/button")).click();
		
		String Path=System.getProperty("user.dir")+"\\BrowserDriverFiles\\FileUploadScript1.exe";
		System.out.println(Path);
		Runtime.getRuntime().exec("\""+Path+"\"");
		Thread.sleep(5000);
		driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div/form/div[2]/button[2]")).click();
		System.out.println("The details are saved");
		
	}

}
