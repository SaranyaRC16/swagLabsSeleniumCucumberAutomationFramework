package com.swaglabs.automation.factory;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class ObjectManager {

	Properties prop;

	public ObjectManager(Properties prop) {
		this.prop = prop;
	}

	public ChromeOptions chromeOptions() {
		ChromeOptions co = new ChromeOptions();
		if (Boolean.parseBoolean(prop.getProperty("headless"))) {
			co.addArguments("--headless");
		}
		if (Boolean.parseBoolean(prop.getProperty("incognito"))) {
			co.addArguments("--incognito");
		}

		// selenium Grid Local
		if (prop.getProperty("remote").equalsIgnoreCase("seleniumgridlocal")) {
			co.setBrowserVersion("latest");
			co.setPlatformName("LINUX");
		}

		// Selenium Docker or Kubernetes
		if (prop.getProperty("remote").equalsIgnoreCase("seleniumgriddockerized")) {
			co.addArguments("--incognito");
			co.addArguments("--no-sandbox");
			co.addArguments("--disable-dev-shm-usage");
			co.addArguments("--disable-gpu");
			co.addArguments("--remote-allow-origins=*");
		}

		// Selenoid Grid
		if (prop.getProperty("remote").equalsIgnoreCase("selenoidgrid")) {
			Map<String, Object> selenoidOptions = new HashMap<String, Object>();
			selenoidOptions.put("screenResolution", "1280x1024x24");
			selenoidOptions.put("enabledVNC", true);
			selenoidOptions.put("testname", System.getProperty("testName"));
			co.setCapability("selenoid:options", selenoidOptions);
		}

		return co;
	}

	public FirefoxOptions firefoxOptions() {
		FirefoxOptions fo = new FirefoxOptions();
		if (Boolean.parseBoolean(prop.getProperty("headless"))) {
			fo.addArguments("--headless");
		}
		if (Boolean.parseBoolean(prop.getProperty("incognito"))) {
			fo.addArguments("-private");
		}
		// selenium Grid Local
		if (prop.getProperty("remote").equalsIgnoreCase("seleniumgridlocal")) {
			fo.setBrowserVersion("latest");
			fo.setPlatformName("LINUX");
		}

		// selenium Grid Dockerized
		if (prop.getProperty("remote").equalsIgnoreCase("seleniumgriddockerized")) {
			fo.addArguments("-private");
			fo.addArguments("--no-sandbox");
			fo.addArguments("--disable-dev-shm-usage");
			fo.addArguments("--disable-gpu");
		}

		// selenoid Options
		if (prop.getProperty("remote").equalsIgnoreCase("selenoidgrid")) {
			Map<String, Object> selenoidOptions = new HashMap<String, Object>();
			selenoidOptions.put("screenResolution", "1280x1024x24");
			selenoidOptions.put("enabledVNC", true);
			selenoidOptions.put("testname", System.getProperty("testName"));
			fo.setCapability("selenoid:options", selenoidOptions);
		}
		return fo;

	}
	
	public EdgeOptions edgeOptions() {
		EdgeOptions eo = new EdgeOptions();
		if(Boolean.parseBoolean(prop.getProperty("headless"))) {
			eo.addArguments("--headless");
			
		}
		if(Boolean.parseBoolean(prop.getProperty("incognito"))) {
			eo.addArguments("--inprivate");
			
		}
		
		//selenium grid local
		if(prop.getProperty("remote").equalsIgnoreCase("seleniumgridlocal")) {
			eo.setBrowserVersion("latest");
			eo.setPlatformName("LINUX");
		}
		
		//selenium grid dockerized
		if(prop.getProperty("remote").equalsIgnoreCase("seleniumgriddockerized")) {
			eo.addArguments("--no-sandbox");
			eo.addArguments("--disable-dev-shm-usage");
			eo.addArguments("--disable-gpu");
		}
		
		//selenoid grid
		if(prop.getProperty("remote").equalsIgnoreCase("selenoidgrid")) {
		Map<String, Object> selenoidOptions = new HashMap<String, Object>();
		selenoidOptions.put("screenResolution", "1024x1024x24");
		selenoidOptions.put("enableVNC", true);
		selenoidOptions.put("testname", System.getProperty("testName"));
		eo.setCapability("selenoid:options", selenoidOptions);
	}
return eo;
	}
}
