package com.ecommerce.testRunners;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.pageObjects.AuthenticationPage;

import baseTest.baseTest;


public class LoginTest extends baseTest{
	
		WebDriver driver;
		AuthenticationPage ap;
		
		@BeforeMethod
		public void  preConditions() {
			 driver = new ChromeDriver();
			 driver.manage().window().maximize();
			driver.get("http://www.automationpractice.pl/index.php?controller=authentication&back=my-account");
			ap = new AuthenticationPage(driver);
		}
		
		@AfterMethod
		public void postConditions() {
			driver.quit();
		}

		@Test
		public void empty_Fields() {
		ap.doLogin("","");
		}
		
		@Test
		public void invalidEmailFormat() {
			ap.enteremailvalue("admin");
			ap.enterpwdvalue("admin123");
		}
	}



