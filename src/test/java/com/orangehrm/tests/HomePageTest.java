package com.orangehrm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExentReportManager;

public class HomePageTest extends BaseClass {

	private LoginPage loginPage;
	private HomePage homePage;

	@BeforeMethod
	public void setUpPages() {
		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());

	}

	@Test(dataProvider = "validLoginData", dataProviderClass = DataProviders.class)
	public void verifyOrangeHRMLogo(String UserName, String Password) {
//		ExentReportManager.startTest("Homepage Test verify logo test");
		ExentReportManager.logStep("Navigating to Home page entering username and password");
		loginPage.login(UserName, Password);
		ExentReportManager.logStep("Verifying logo is visible or not");
		Assert.assertTrue(homePage.verifyOrangeHRMLogo(), "Logo is not visible");
		ExentReportManager.logStep("Validation successfull!");
		ExentReportManager.logStep("Logged out successfully!");

	}

}
