package com.ecommerce.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AuthenticationPage {
private WebDriver driver ;
	
	final private By emailTf = By.id("email");
	final private By pwsTf = By.id("passwd");
	final private By signInBtn = By.id("SubmitLogin");

	public AuthenticationPage(WebDriver driver) {
		this.driver = driver;
	}
	
	
	public void enteremailvalue(String emailValue) {
		driver.findElement(emailTf).sendKeys(emailValue);
	}
	
	public void enterpwdvalue(String pwsdValue) {
		driver.findElement(pwsTf).sendKeys(pwsdValue);
	}
	
	public void clickSignIn() {
		driver.findElement(signInBtn).click();
	}
	
	public void doLogin(String emailValue, String pwsdValue) {
		driver.findElement(emailTf).sendKeys(emailValue);
		driver.findElement(pwsTf).sendKeys(pwsdValue);
		driver.findElement(signInBtn).click();
	}
}




