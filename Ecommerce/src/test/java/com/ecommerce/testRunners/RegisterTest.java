package com.ecommerce.testRunners;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


import com.ecommerce.pageObjects.Registeration;

public class RegisterTest {
	WebDriver driver;
	Registeration r;
	
	@BeforeMethod
	public void  preConditions() {
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();
		driver.get("http://www.automationpractice.pl/index.php?controller=authentication&back=my-account#account-creation");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		r = new Registeration(driver);
	}
	
	@AfterMethod
	public void postConditions() {
		driver.quit();
	}

	@Test(priority = 1)
	public void emptyRequiredFields() {
		r.enterRegisterDetails("","", "", "");
	}
	
	@Test(priority = 2)
	public void invalidEmail() {
		r.enterRegisterDetails("admin", "bca", "", "admin435");
	}
	
	@Test(priority = 3)
	public void weakPassword() {
		r.enterRegisterDetails("admin", "bca", "admin23@gmail.com", "adm");
	}
	
	@Test(priority = 4)
	public void successfulValidData() {
		r.enterRegisterDetails("admin", "bca", "admin23@gmail.com", "admin435");
	}
}
