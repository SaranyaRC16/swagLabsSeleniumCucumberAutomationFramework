package com.swaglabs.automation.pages;

import org.openqa.selenium.WebDriver;

import com.swaglabs.automation.utils.SeleniumUtils;

public class HomePage {
	WebDriver driver;
	SeleniumUtils sUtils;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		sUtils = new SeleniumUtils(driver);
	}
	
	

}
