package com.swaglabs.automation.basetest;

import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.swaglabs.automation.factory.DriverFactory;
import com.swaglabs.automation.pages.LoginPage;

public class BaseTest {
	
	WebDriver driver;
	DriverFactory df;
	Properties prop;
	protected LoginPage loginPage;
	
	static final Logger log = LogManager.getLogger("BaseTest.class");
	
	@BeforeTest
	public void setUp() {
		df=new DriverFactory();
		prop = df.initProp();
		driver = df.launchApplication(prop);
		loginPage = new LoginPage(driver);
	}
	
	@AfterMethod
	public void attachScreenshotOnFailure(ITestResult result) {
		if(!result.isSuccess()) {
			log.error("*****Test "+result.getName()+" failed. Attaching screenshot for reference*****");
			ChainTestListener.log("Test Failed. Attached Screenshot for reference");
			ChainTestListener.embed(DriverFactory.getScreenshot(),"image/png");
			
		}
		
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
