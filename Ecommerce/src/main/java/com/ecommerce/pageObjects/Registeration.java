package com.ecommerce.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Registeration {
	private WebDriver driver;
	
	private By email = By.id("email_create");
	//private By registerbtn = 
	private By genderTf = By.id("id_gender1");
	private By firstNameTf = By.id("customer_firstname");
	private By lastNameTf = By.id("customer_lastname");
	private By emailTf = By.id("email");
	private By passTf = By.xpath("//input [@type='Password']");
	private By submitBtn = By.id("submitAccount");
	
	public  Registeration(WebDriver driver) {
		this.driver = driver;
	}
	
	public void enterRegisterDetails(String fn,String ls,String email,String pswd) {
		driver.findElement(firstNameTf).sendKeys(fn);
		driver.findElement(lastNameTf).sendKeys(ls);
		driver.findElement(emailTf).sendKeys(email);
		driver.findElement(passTf).sendKeys(pswd);
		driver.findElement(submitBtn).click();
	}
}
