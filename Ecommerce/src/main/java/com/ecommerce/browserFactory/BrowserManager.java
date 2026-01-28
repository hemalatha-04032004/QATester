package com.ecommerce.browserFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserManager {
	private WebDriver driver;
	
	public WebDriver browserInit(String browserName) {
		browserName = browserName.toLowerCase();
		switch(browserName) {
		case"chrome":
			driver = new ChromeDriver();
			break;
		case"firefox":
			driver = new FirefoxDriver();
			break;
		case"edge":
			driver = new EdgeDriver();
			break;
		
		default:
			System.out.println("===Invalid browser=====");
		}
	
		return driver;
	}

	

}
