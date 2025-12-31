package com.swaglabs.automation.factory;

import static com.swaglabs.automation.errors.AppErrors.BROWSER_NOT_FOUND;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.swaglabs.automation.exceptions.BrowserExceptions;

public class DriverFactory {

	public static WebDriver driver;
	Properties prop;
	ObjectManager objManager;
	// public static highlight;

	public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();
	private static final Logger log = LogManager.getLogger("DriverFactory.class");

	public static WebDriver getDriver() {
		return tlDriver.get();
	}

	public void initDriver(String browserName) {
		log.info("*****BROWSER USED: " + browserName + " *****");
		objManager = new ObjectManager(prop);
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			if (!prop.getProperty("remote").contains("false")) 
				initRemoteDriver(browserName);
			else
			tlDriver.set(new ChromeDriver(objManager.chromeOptions()));
			break;

		case "firefox":
			if (!prop.getProperty("remote").contains("false"))
				initRemoteDriver(browserName);

			else
				tlDriver.set(new FirefoxDriver(objManager.firefoxOptions()));
			break;

		case "edge":
			if (!prop.getProperty("remote").contains("false"))
				initRemoteDriver(browserName);

			else
				tlDriver.set(new EdgeDriver(objManager.edgeOptions()));
			break;

		case "safari":
			if (!prop.getProperty("remote").contains("false"))
				log.error("*****REMOTE EXECUTION NOT SUPPORTED FOR " + browserName + " *****");
			else
				tlDriver.set(new EdgeDriver(objManager.edgeOptions()));
			break;
		default:
			log.error("*****INVALID BROWSER:" + browserName + " *****");
			throw new BrowserExceptions(BROWSER_NOT_FOUND);
		}

	}

	public void initRemoteDriver(String browserName) {

		switch (browserName) {
		case "chrome":
			try {
				tlDriver.set(new RemoteWebDriver(new URL(prop.getProperty("hubUrl")), objManager.chromeOptions()));
			} catch (MalformedURLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			break;

		case "firefox":
			try {
				tlDriver.set(new RemoteWebDriver(new URL(prop.getProperty("hubUrl")), objManager.firefoxOptions()));
			} catch (MalformedURLException e) {
				e.printStackTrace();
			}
			break;

		case "edge":
			try {
				tlDriver.set(new RemoteWebDriver(new URL(prop.getProperty("hubUrl")), objManager.edgeOptions()));
			} catch (MalformedURLException e) {
				e.printStackTrace();
			}
			break;

		}

	}
	
	public Properties initProp() {
		try {
			FileInputStream ip = new FileInputStream(".\\src\\test\\resources\\config\\config.properties");
			prop = new Properties();
			try {
				prop.load(ip);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return prop;
		
	}
	
	public WebDriver launchApplication(Properties prop) {
		String browserName = prop.getProperty("browser");
		String Url = prop.getProperty("url");
		initDriver(browserName);
		getDriver().get(Url);
		getDriver().manage().window().maximize();
		getDriver().manage().deleteAllCookies();
		System.out.println("DRIVER VALUE"+getDriver());
		return getDriver();
	}
	
	public static String takeScreenshot() {
		File srcFile = ((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.FILE);
		String path = System.getProperty("user.dir")+File.separator+"\\screenshot"+File.separator+"screenshot_"+System.currentTimeMillis()+".png";
		File destination = new File(path);
		try {
			FileHandler.copy(srcFile, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return path;
	}
	
	public static byte[] getScreenshot() {
		return ((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.BYTES);
	}

	
	

}
