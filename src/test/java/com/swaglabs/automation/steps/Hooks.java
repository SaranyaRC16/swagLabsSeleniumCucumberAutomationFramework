package com.swaglabs.automation.steps;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

import com.swaglabs.automation.factory.DriverFactory;
import com.swaglabs.automation.pages.HomePage;
import com.swaglabs.automation.pages.LoginPage;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	public DriverFactory df;
	Properties prop;
	public LoginPage loginPage;
	public WebDriver driver;
	
	@Before
    public void setUp() {
        df = new DriverFactory();
        prop = df.initProp();

        String browserName = System.getProperty("browser");
        if (browserName != null) {
            prop.setProperty("browser", browserName);
        }

        driver = df.launchApplication(prop);
        loginPage = new LoginPage(driver);
    }

    @After
    public  void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

    public LoginPage getLoginPage() {
        return loginPage;
    }

    public Properties getProperties() {
    	FileInputStream ip = null;
		try {
			ip = new FileInputStream(".\\src\\test\\resources\\config\\qaConfig.properties");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	try {
			prop.load(ip);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return prop;
    }
}
