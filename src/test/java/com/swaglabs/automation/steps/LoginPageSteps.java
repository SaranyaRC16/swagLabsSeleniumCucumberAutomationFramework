package com.swaglabs.automation.steps;

import org.testng.Assert;

import com.swaglabs.automation.pages.HomePage;
import com.swaglabs.automation.pages.LoginPage;
import com.swaglabs.automation.utils.SearchContext;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPageSteps {
	
	public HomePage homePage;
	public LoginPage loginPage;
	public SearchContext searchContext;
	
	public LoginPageSteps(Hooks hooks, SearchContext searchContext) {
		 loginPage = hooks.getLoginPage();
		 this.searchContext = searchContext;
	}

	
	@Given("when user is on the login page")
	public void when_user_is_on_the_login_page() {
	
	 
	}

	@When("user checks for the login page url")
	public void user_checks_for_the_login_page_url() {
		searchContext.setContext("actualUrl", loginPage.fetchLoginUrl());
	    
	}

	@Then("login page url should be displayed correctly")
	public void login_page_url_should_be_displayed_correctly() {
		String actualUrl =(String) searchContext.getContext("actualUrl");
		Assert.assertTrue(actualUrl.contains("https://www.saucedemo.com/"));
	}

	@When("user checks for the login page title")
	public void user_checks_for_the_login_page_title() {
		searchContext.setContext("actualTitle", loginPage.fetchLoginTitle());
	}

	@Then("login page title should be displayed correctly")
	public void login_page_title_should_be_displayed_correctly() {
		String actualTitle =(String) searchContext.getContext("actualTitle");
		Assert.assertTrue(actualTitle.contains("Swag Labs"));
	}
	
	@When("user performs login with incorrect {string} or incorrect {string}")
	public void user_performs_login_with_incorrect_or_incorrect(String username, String password) {
		searchContext.setContext("actualError",loginPage.checkForLoginError(username, password));
		
	}

	@Then("{string} should be displayed")
	public void should_be_displayed(String expectedError) {
		String actualError = (String) searchContext.getContext("actualError");
		Assert.assertEquals(actualError, expectedError);
	}
}
