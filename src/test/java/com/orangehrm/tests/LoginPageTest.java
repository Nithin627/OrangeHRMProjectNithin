package com.orangehrm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExentReportManager;

public class LoginPageTest extends BaseClass {

	private LoginPage loginPage;
	private HomePage homePage;

	@BeforeMethod
	public void setUpPages() {
		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());

	}

	@Test(dataProvider = "validLoginData", dataProviderClass = DataProviders.class)
	public void verifyValidLoginTest(String UserName, String Password) {
//		ExentReportManager.startTest("Valid login Test");
		ExentReportManager.logStep("Navigating to login page entering username and password");
		loginPage.login(UserName, Password);
		ExentReportManager.logStep("Verifying admin tab is visible or not");
		Assert.assertTrue(homePage.isAdminTabVisible(), "Admin tab shoould be visible after successful login");
		ExentReportManager.logStep("Validation successfull!");
		homePage.logOut();
		ExentReportManager.logStep("Logged out successfully!");
		staticWait(4);

	}

	@Test(dataProvider = "InValidLoginData", dataProviderClass = DataProviders.class)
	public void verifyInvalidLoginTest(String UserName, String Password) {
//		ExentReportManager.startTest("Invalid login Test");
		ExentReportManager.logStep("Navigating to login page entering username and password");
		loginPage.login(UserName, Password);
		String expectedErrorMsg = "Invalid credentialsg";
		Assert.assertTrue(loginPage.verifyErrorMsg(expectedErrorMsg), "Test Failed Invalid Error Msg");
		ExentReportManager.logStep("Validation successfull!");
		ExentReportManager.logStep("Logged out successfully!");
	}

}
