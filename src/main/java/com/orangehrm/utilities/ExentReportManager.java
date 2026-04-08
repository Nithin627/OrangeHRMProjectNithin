package com.orangehrm.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExentReportManager {

	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();
	private static Map<Long, WebDriver> driverMap = new HashMap<Long, WebDriver>();

	public synchronized static ExtentReports getReport() {
		if (extent == null) {
//			String reportPath = System.getProperty("user.dir") + "/src/test/resourcess/ExtentReport/ExtentReport.html";
			String reportPath = System.getProperty("user.dir") + "/src/test/resources/ExtentReport/ExtentReport.html";

			ExtentSparkReporter exentSparkReporter = new ExtentSparkReporter(reportPath);
			exentSparkReporter.config().setReportName("Automation Test Report");
			exentSparkReporter.config().setDocumentTitle("OrangeHRM Report");
			exentSparkReporter.config().setTheme(Theme.DARK);

			extent = new ExtentReports();
			extent.attachReporter(exentSparkReporter);
			extent.setSystemInfo("OS", System.getProperty("os.name"));
			extent.setSystemInfo("Java Version", System.getProperty("java.version"));
			extent.setSystemInfo("User Name", System.getProperty("user.name"));

		}

		return extent;

	}

//	Start Test
	public synchronized static ExtentTest startTest(String testName) {
		ExtentTest extentTest = getReport().createTest(testName);
		test.set(extentTest);

		return extentTest;

	}

//	End Test
	public synchronized static void endTest() {

		getReport().flush();
	}

//	Get current Thread test
	public synchronized static ExtentTest getTest() {
		return test.get();
	}

//	Method to get the name of the current test
	public static String getTestName() {
		ExtentTest currentTest = getTest();
		if (currentTest != null) {
			return currentTest.getModel().getName();
		} else {
			return "No test is active for this thread";
		}

	}

//	Log steps
	public static void logStep(String logMsg) {
		getTest().info(logMsg);
	}

//	Log a step validation with screenshot
	public static void logSepWithSceenShot(WebDriver driver, String logMsg, String screenShotMsg) {

		getTest().pass(logMsg);
//		screenShot method
		attachScreenShot(driver, screenShotMsg);

	}

//	Log a Failure
	public static void logFailue(WebDriver driver, String logMsg, String screenShotMsg) {
		String colorMessage = String.format("<span style='color:red;'>%s</span>", logMsg);
		getTest().fail(colorMessage);
//		screenShot method
		attachScreenShot(driver, screenShotMsg);
	}

// Log a skip
	public static void logSkip(String logMsg) {
		String colorMessage = String.format("<span style='color:orange;'>%s</span>", logMsg);
		getTest().skip(colorMessage);
	}

//	take Screenshot with date and time
	public synchronized static String takeScreenShot(WebDriver driver, String screenShotName) {
		TakesScreenshot ss = (TakesScreenshot) driver;

		File src = ss.getScreenshotAs(OutputType.FILE);
//		For date and time for file name
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
//		Saving ss to file
		String destPath = System.getProperty("user.dir") + "/src/test/resources/screenshots/" + screenShotName + "_"
				+ timeStamp + ".png";

		File finalPath = new File(destPath);
		try {
			FileUtils.copyFile(src, finalPath);
		} catch (IOException e) {

			e.printStackTrace();
		}
//		Convert ss to base64 
		String base64Format = convertToBase64(src);
		return base64Format;

	}

//	Convert ss to base64 format
	public static String convertToBase64(File screenShotFile) {

		String base64Format = "";

		try {
			byte[] fileContent = FileUtils.readFileToByteArray(screenShotFile);

//			convert byte to base64F
			base64Format = Base64.getEncoder().encodeToString(fileContent);
		} catch (IOException e) {

			e.printStackTrace();
		}

		return base64Format;
	}

//	attach screen shot to report using base64
	public synchronized static void attachScreenShot(WebDriver driver, String message) {
		try {
			String screenShotBase64 = takeScreenShot(driver, getTestName());
			getTest().info(message, com.aventstack.extentreports.MediaEntityBuilder
					.createScreenCaptureFromBase64String(screenShotBase64).build());
		} catch (Exception e) {
			getTest().fail("Failed to attach screenshot" + message);

			e.printStackTrace();
		}

	}

//	Register webDriver for current Thread
	public static void registerDriver(WebDriver driver) {

		driverMap.put(Thread.currentThread().getId(), driver);

	}

}
