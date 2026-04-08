package com.orangehrm.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExentReportManager;

public class TestListener implements ITestListener {
	private static final Logger logger = LogManager.getLogger(TestListener.class);

	public void onStart(ITestContext context) {
//		logger.info("Test Suite Started!!!");
//		initialize the extent reports
		ExentReportManager.getReport();

	}

	public void onFinish(ITestContext context) {
//		Flush the report
		ExentReportManager.endTest();
//		logger.info("Test Suite Completed!!!");
	}

	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExentReportManager.startTest(testName);
		ExentReportManager.logStep("Test Started: " + testName);
//		logger.info("Started!! " + result.getMethod().getMethodName());
//		logger.info("Description!! " + result.getMethod().getDescription());

	}

	public void onTestSuccess(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExentReportManager.logSepWithSceenShot(BaseClass.getDriver(), "Test passed Successfully ",
				"Test Success: " + testName);
//		logger.info("Passed!! " + result.getMethod().getMethodName());

	}

	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		String failureMsg = result.getThrowable().getMessage();
		ExentReportManager.logFailue(BaseClass.getDriver(), "Test Failed!", "Test Failed: " + testName);
		ExentReportManager.logStep(failureMsg);
//		ExentReportManager.logSepWithSceenShot(BaseClass.getDriver(), null, null);
//		logger.error("Failure!! " + result.getMethod().getMethodName());
	}

	public void onTestSkipped(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExentReportManager.logSkip("Test Skipped: " + testName);
//		logger.info("Skipped!! " + result.getMethod().getMethodName());
	}

}
