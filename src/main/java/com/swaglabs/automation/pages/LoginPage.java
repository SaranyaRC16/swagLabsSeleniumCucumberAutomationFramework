package com.swaglabs.automation.pages;

import static com.swaglabs.automation.constants.AppConstants.DEFAULT_TIMEOUT;
import static com.swaglabs.automation.constants.AppConstants.MEDIUM_TIMEOUT;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.swaglabs.automation.utils.SeleniumUtils;

public class LoginPage {
	
	WebDriver driver;
	SeleniumUtils sUtils;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		sUtils = new SeleniumUtils(driver);
	}
	
	private final By username = By.id("user-name");
	private final By password = By.id("password");
	private final By login = By.cssSelector("input[name='login-button']");
	private final By loginError = By.cssSelector("h3[data-test='error']");
	private final By acceptedUsernames = By.cssSelector("div[id='login_credentials']");
	private final By acceptedPassword = By.cssSelector("div[class='login_password']");
	
	public String fetchLoginUrl() {
		return sUtils.fetchUrl();
	}
	
	public String fetchLoginTitle() {
		return sUtils.fetchTitle();
	}

	
	public String checkForLoginError(String username, String password) {
		sUtils.sendKeysWithWait(this.username, MEDIUM_TIMEOUT, username);
		sUtils.sendKeys(this.password, password);
		sUtils.doClick(login);
		return sUtils.getElementTextWithWait(loginError, DEFAULT_TIMEOUT);
		
	}
	
	public HomePage loginToApplication(String username, String password) {
		sUtils.sendKeysWithWait(this.username, MEDIUM_TIMEOUT, username);
		sUtils.sendKeys(this.password, password);
		sUtils.doClick(login);
		return new HomePage(driver);
	}
	
	public Map<String, String> fetchLoginPageFooterData() {
		Map<String, String> map = new HashMap<String,String>();
		String acceptedUsrnames = sUtils.getElementText(acceptedUsernames);
		String acceptedPwd = sUtils.getElementText(acceptedPassword);
		map.put("acceptedUsernames", acceptedUsrnames);
		map.put("acceptedPassword", acceptedPwd);
		return map;
		
		}
}
