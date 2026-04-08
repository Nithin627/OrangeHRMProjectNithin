package com.orangehrm.tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExentReportManager;

public class DummyTest extends BaseClass {

	@Test
	public void dummyTest() {
//		ExentReportManager.startTest("Dummy test1");

		String title = getDriver().getTitle();
		ExentReportManager.logStep("Verifying the title");
		assert title.equals("OrangeHRM") : "Test Fail - Title not matching";
		
		System.out.println("Test Passed...");
//		ExentReportManager.logSkip("This case is Skipped!");
		throw new SkipException("Skipping the test as part of testing");

	}

}
