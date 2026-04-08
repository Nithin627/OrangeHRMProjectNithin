package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class HomePage {

	private ActionDriver actionDriver;

	private By adminTab = By.xpath("//span[text()='Admin']");
	private By userIdBtn = By.cssSelector("p[class='oxd-userdropdown-name']");
	private By logOutBtn = By.xpath("//a[text()='Logout']");
	private By orangeHRMLopgo = By.xpath("//div[@class='oxd-brand-banner']//img");

	/**
	 * public HomePage(WebDriver driver) { this.actionDriver = new
	 * ActionDriver(driver); }
	 */

	public HomePage(WebDriver driver) {
		this.actionDriver = BaseClass.getActionDriver();
	}

	public boolean isAdminTabVisible() {
		return actionDriver.isDisplayed(adminTab);
	}

	public boolean verifyOrangeHRMLogo() {
		return actionDriver.isDisplayed(orangeHRMLopgo);
	}

	public void logOut() {
		actionDriver.click(userIdBtn);
		actionDriver.click(logOutBtn);
	}

}
