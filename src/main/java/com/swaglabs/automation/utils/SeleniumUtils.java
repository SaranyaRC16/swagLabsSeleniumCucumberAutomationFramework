package com.swaglabs.automation.utils;

import static com.swaglabs.automation.errors.AppErrors.VALUE_NOT_FOUND;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.swaglabs.automation.exceptions.SeleniumExceptions;

public class SeleniumUtils {
	
	WebDriver driver;
	static Logger log = LogManager.getLogger("SeleniumUtils.class");
	
	public SeleniumUtils(WebDriver driver) {
		this.driver= driver;
	}
	
	public String fetchUrl() {
		return driver.getCurrentUrl();
	}
	
	public String fetchTitle() {
		return driver.getTitle();
	}
	
	public void nullCheck(CharSequence... value) {
		if(value==null) {
			log.warn(VALUE_NOT_FOUND);;
			throw new SeleniumExceptions(VALUE_NOT_FOUND);
		}
	}
	
	public WebElement goToElement(By locator) {
		return driver.findElement(locator);
	}
	
	public WebElement goToElementWithWait(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public void sendKeysWithWait(By locator, int timeout,CharSequence... value) {
		nullCheck(value);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		ele.clear();
		ele.sendKeys(value);
		
	}
	
	public void sendKeys(By locator, CharSequence... value) {
		WebElement ele = goToElement(locator);
		ele.clear();
		ele.sendKeys(value);
	}
	
	public void doClick(By locator) {
		goToElement(locator).click();
	}
	
	public void doClickWhenReady(By locator, int timeout) {
		goToElementWithWait(locator, timeout).click();
	}
	
	public String getElementTextWithWait(By locator, int timeout) {
		return goToElementWithWait(locator, timeout).getText().trim();
	}
	
	public String getElementText(By locator) {
		return goToElement(locator).getText();
	}

}
