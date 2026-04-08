package com.orangehrm.base;

import java.awt.geom.IllegalPathStateException;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.utilities.ExentReportManager;
import com.orangehrm.utilities.LoggerManager;

public class BaseClass {

	protected static Properties prop;
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private static ThreadLocal<ActionDriver> actionDriver = new ThreadLocal<>();
//	protected static WebDriver driver;
//	private static ActionDriver actionDriver;
	public static final Logger logger = LoggerManager.getLogger(BaseClass.class);

	@BeforeSuite
	public void loadConfig() throws IOException {
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resourcess/config.properties");
		prop.load(fis);
//		staticWait(2);
		logger.info("config.properties file loaded");

//		start the extent report
//		ExentReportManager.getReport(); --This has been implemented in Testlisteners
	}

	@BeforeMethod
//	@BeforeClass
	public synchronized void setUp() throws IOException {
		System.out.println("Setting up WebDriver for: " + this.getClass().getSimpleName());
		launchBrowser();
		configBrowser();

		logger.info("webDriver initialized and browser maximized");
//		logger.trace("This is a Trace messages");
//		logger.error("This is a Error messages");
//		logger.debug("This is a Debug messages");
//		logger.fatal("This is a Fatal message");
//		logger.warn("This is a Warn Message");
//		Initialize the action driver once
//		if (actionDriver == null) {
//			actionDriver = new ActionDriver(driver);
//			logger.info("Action driver instance is created");
//		}

		actionDriver.set(new ActionDriver(getDriver()));
		logger.info("Actionriver intialize for thread: " + Thread.currentThread().getId());

	}

	private synchronized void launchBrowser() {
		String browser = prop.getProperty("browser");

		if (browser.equalsIgnoreCase("chrome")) {
//			driver = new ChromeDriver();

			driver.set(new ChromeDriver());
			ExentReportManager.registerDriver(getDriver());
			logger.info("Chrome Driver instance is created" + Thread.currentThread().getId());
		} else if (browser.equalsIgnoreCase("edge")) {
//			driver = new EdgeDriver();

			driver.set(new EdgeDriver());
			ExentReportManager.registerDriver(getDriver());
			logger.info("Edge Driver instance is created");

		} else if (browser.equalsIgnoreCase("firefox")) {
//			driver = new FirefoxDriver();

			driver.set(new FirefoxDriver());
			ExentReportManager.registerDriver(getDriver());
			logger.info("Firefox Driver instance is created");

		} else {
			throw new IllegalArgumentException("Browser not supported: " + browser);
		}
	}

	private void configBrowser() {

		int implicitWait = Integer.parseInt(prop.getProperty("implicitwait"));
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

		getDriver().manage().window().maximize();

		try {
			getDriver().get(prop.getProperty("url"));
		} catch (Exception e) {

			logger.error("Failed to navigate to the URL: " + e.getMessage());
		}
	}

	@AfterMethod
//	@AfterClass
	public synchronized void tearDown() {
		if (getDriver() != null) {
			try {
				getDriver().quit();
			} catch (Exception e) {

				logger.error("Unable to quit the driver: " + e.getMessage());
			}
		}
		logger.info("Web driver instance is closed" + Thread.currentThread().getId());
		driver.remove();
		actionDriver.remove();
//		driver = null;
//		actionDriver = null;
//		ExentReportManager.endTest(); --This has been Implemented in Test Listeners

	}

	public void staticWait(int sec) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(sec));
	}

	public static Properties getProp() {
		return prop;
	}

	/**
	 * public WebDriver getDriver() { return driver; }
	 */

	public static WebDriver getDriver() {

		if (driver.get() == null) {
			logger.info("WebDriver is not initialized");
			throw new IllegalPathStateException("WebDriver is not initialized");
//			throw new IllegalStateException("WebDriver is not initialized");
		}

		return driver.get();

	}

	public static ActionDriver getActionDriver() {
		if (actionDriver.get() == null) {
			logger.info("ActionDriver is not initialized");
			throw new IllegalPathStateException("ActionDriver is not initialized");
//			throw new IllegalStateException("ActionDriver is not initialized");
		}

		return actionDriver.get();

	}

	public void setDriver(ThreadLocal<WebDriver> driver) {
		this.driver = driver;
	}

}
