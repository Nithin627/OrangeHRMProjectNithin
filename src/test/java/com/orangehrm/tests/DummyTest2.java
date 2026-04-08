package com.orangehrm.tests;

import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExentReportManager;

public class DummyTest2 extends BaseClass {

	@Test
	public void dummyTest2() {
//		ExentReportManager.startTest("Dummy test2");
		String title = getDriver().getTitle();
		ExentReportManager.logStep("Verifying the title");
		assert title.equals("OrangeHRMw") : "Test Fail - Title not matching";
		System.out.println("Test Passed...");
		ExentReportManager.logStep("Validation successfull!");

	}

}
