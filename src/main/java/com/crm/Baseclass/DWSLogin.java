package com.crm.Baseclass;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class DWSLogin {
	public static ChromeDriver driver=null;
	
	public static void preCondition() throws InterruptedException
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		Thread.sleep(1000);
		  
		 driver.get("https://demowebshop.tricentis.com/");	 
	 }
	@BeforeMethod
	 public static void login()
	 {
		 driver.findElement(By.className("ico-login")).click();
		 driver.findElement(By.id("Email")).sendKeys("vaishnavipatil@gmail.com");
		 driver.findElement(By.name("Password")).sendKeys("vaishu@123");
		 driver.findElement(By.cssSelector(".button-1.login-button")).click();
		 
	 }
	@AfterMethod
	 public static void logout()
	 {
		 driver.findElement(By.linkText("Log Out")).click();
		 
	 }
	@AfterClass
	 public static void PostCondition()
	 {
		 driver.close();
	 }
	public void OnTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		
	}	
}

