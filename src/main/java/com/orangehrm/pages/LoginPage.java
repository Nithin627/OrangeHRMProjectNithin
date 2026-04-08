package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class LoginPage {
	private ActionDriver actionDriver;

//	Locators

	private By uaserNameField = By.xpath("//input[@name='username']");
	private By passwordField = By.xpath("//input[@name='password']");
	private By loginBtn = By.xpath("//button[@type='submit']");
	private By errorTxt = By.xpath("//p[contains(@class,'oxd-text oxd-text--p oxd')]");

	/**
	 * public LoginPage(WebDriver driver) {
	 * 
	 * this.actionDriver = new ActionDriver(driver);
	 * 
	 * }
	 */

	public LoginPage(WebDriver driver) {
		this.actionDriver = BaseClass.getActionDriver();
	}

	public void login(String uName, String passw) {

		actionDriver.enterText(uaserNameField, uName);
		actionDriver.enterText(passwordField, passw);
		actionDriver.click(loginBtn);

	}

	public boolean isErrorMsgDisplayed() {
		return actionDriver.isDisplayed(errorTxt);

	}

	public String getErrorMsg() {
		return actionDriver.getText(errorTxt);
	}

	public boolean verifyErrorMsg(String expectederror) {
		return actionDriver.compareText(errorTxt, expectederror);

	}

}
