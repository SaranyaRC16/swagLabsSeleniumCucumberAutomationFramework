package com.swaglabs.automation.tests;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.swaglabs.automation.basetest.BaseTest;
import com.swaglabs.automation.utils.ExcelUtils;

public class LoginPageTest extends BaseTest {

	@Test
	public void loginPageUrlShouldBeCorrect() {
		String actualPageUrl = loginPage.fetchLoginUrl();
		Assert.assertTrue(actualPageUrl.contains("https://www.saucedemo.com/"));
	}

	@Test
	public void loginPageTitleShouldBeCorrect() {
		String actualPageTitle = loginPage.fetchLoginTitle();
		Assert.assertEquals(actualPageTitle, "Swag Labs");
	}

	@DataProvider
	public Object[][] getUserLoginFromExcel() {
		Object data[][] = ExcelUtils.getDataFromExcel("UserLogin");
		return data;
	}

	@Test(dataProvider = "getUserLoginFromExcel")
	public void invalidUsernamePasswordShouldThrowError(String username, String password, String expectedError) {
		String actualError = loginPage.checkForLoginError(username, password);
		Assert.assertEquals(actualError, expectedError);
	}

	@Test
	public void FooterDataDisplayShouldBeCorrect() {
		Map<String, String> footerData = loginPage.fetchLoginPageFooterData();
		SoftAssert sAssert = new SoftAssert();
		sAssert.assertTrue(footerData.get("acceptedUsernames").contains("Accepted usernames are"));
		sAssert.assertTrue(footerData.get("acceptedUsernames").contains("standard_user"));
		sAssert.assertTrue(footerData.get("acceptedUsernames").contains("locked_out_user"));
		sAssert.assertTrue(footerData.get("acceptedUsernames").contains("problem_user"));
		sAssert.assertTrue(footerData.get("acceptedUsernames").contains("performance_glitch_user"));
		sAssert.assertTrue(footerData.get("acceptedUsernames").contains("error_user"));
		sAssert.assertTrue(footerData.get("acceptedUsernames").contains("visual_user"));
		sAssert.assertTrue(footerData.get("acceptedPassword").contains("Password for all users"));
		sAssert.assertTrue(footerData.get("acceptedPassword").contains("secret_sauce"));
		sAssert.assertAll();
	}

}
