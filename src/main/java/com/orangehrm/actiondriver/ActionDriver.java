package com.orangehrm.actiondriver;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExentReportManager;

public class ActionDriver {

	private WebDriver driver;
	private WebDriverWait wait;
	public static final Logger logger = BaseClass.logger;

	public ActionDriver(WebDriver driver) {
		this.driver = driver;
		int explictWait = Integer.parseInt(BaseClass.getProp().getProperty("explicitwait"));
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(explictWait));
		logger.info("Webdriver instance created..." + Thread.currentThread().getId());
	}

	public void click(By by) {

		String elementDescription = getElementDescription(by);
		try {

			waitForElementtobeClickable(by);
			applyBorder(by, "green");
			driver.findElement(by).click();
			ExentReportManager.logStep("Clicked an element: " + elementDescription);
			logger.info("Clicked an element -->" + elementDescription);
		} catch (Exception e) {
			applyBorder(by, "red");
			ExentReportManager.logFailue(BaseClass.getDriver(), "Unable to click element: ",
					elementDescription + "_unable to click");
			logger.error("Unable to click the element: " + e.getMessage());

		}
	}

	public void enterText(By by, String value) {
		try {

			waitForElementTobeVisible(by);
			applyBorder(by, "green");
			driver.findElement(by).clear();
			driver.findElement(by).sendKeys(value);
			logger.info("Entered text on : " + getElementDescription(by) + " " + value);
		} catch (Exception e) {
			applyBorder(by, "red");
			logger.error("Unable to enter the text: " + e.getMessage());
		}
	}

	public String getText(By by) {

		try {
			waitForElementTobeVisible(by);
			applyBorder(by, "green");
			return driver.findElement(by).getText();
		} catch (Exception e) {
			applyBorder(by, "red");
			logger.error("Unable to get the text: " + e.getMessage());
			return "";
		}

	}

	public boolean compareText(By by, String expetcedTxt) {
		try {
			waitForElementTobeVisible(by);
			String actualTxt = driver.findElement(by).getText();

			if (expetcedTxt.equals(actualTxt)) {
				applyBorder(by, "green");
				logger.info("Text are Matching: " + "{" + actualTxt + "}" + " equal " + "{" + expetcedTxt + "}");
				ExentReportManager.logSepWithSceenShot(BaseClass.getDriver(), "compare Text",
						"Text verified Successfully! " + actualTxt + " equals " + expetcedTxt);
				return true;
			} else {
				applyBorder(by, "red");
				logger.error("Text not Matching: " + "{" + actualTxt + "}" + " not equal " + "{" + expetcedTxt + "}");
				ExentReportManager.logFailue(BaseClass.getDriver(), "Text Comparison Failed!",
						"Text comparision failed! " + actualTxt + " not equals " + expetcedTxt);
			}
		} catch (Exception e) {
			applyBorder(by, "red");
			logger.error("Unable to compare texts: " + e.getMessage());

		}
		return false;
	}

	public boolean isDisplayed(By by) {
		try {
			waitForElementTobeVisible(by);
			applyBorder(by, "green");
			logger.info("Element is displyed: " + getElementDescription(by));
			ExentReportManager.logSepWithSceenShot(BaseClass.getDriver(), "Element is displyed: ",
					"Element is displyed: " + getElementDescription(by));
			return driver.findElement(by).isDisplayed();

//			boolean isDisplayed = driver.findElement(by).isDisplayed();
//			if (isDisplayed) {
//				logger.info("Element is displyed: " + getElementDescription(by));
//				return isDisplayed;
//			} else {
//				
//				return false;
//			}
		} catch (Exception e) {
			applyBorder(by, "red");
			logger.error("Element not dispalyed: " + e.getMessage());
			ExentReportManager.logFailue(BaseClass.getDriver(), "Element not dispalyed: ",
					"Element not dispalyed: " + getElementDescription(by));
			return false;
		}

	}

	public void wiatForPageLoad(int timeOutInSec) {
		try {
			wait.withTimeout(Duration.ofSeconds(timeOutInSec)).until(WebDriver -> ((JavascriptExecutor) WebDriver))
					.executeScript("return document.readyState").equals("complete");
			logger.info("Page loaded successfully.");

		} catch (Exception e) {
			logger.error("Page did not load within " + timeOutInSec + "seconds.Exception: " + e.getMessage());
		}

	}

	public void scrollToElement(By by) {

		try {
			applyBorder(by, "green");
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement element = driver.findElement(by);
			js.executeScript("arguments[0].scrollIntoView(true)", element);
		} catch (Exception e) {
			applyBorder(by, "red");
			logger.error("Unable to locate element: " + e.getMessage());
		}

	}

	public String getElementDescription(By locator) {

		if (driver == null) {
			return "driver is null";
		}

		if (locator == null) {
			return "Locator is null";
		}

		try {
			WebElement element = driver.findElement(locator);

			String name = element.getAttribute("name");
			String id = element.getAttribute("id");
			String text = element.getText();
			String className = element.getAttribute("class");
			String plceHolder = element.getAttribute("plceholder");

			if (isNotEmpty(name)) {
				return "Element with name: " + name;

			} else if (isNotEmpty(id)) {
				return "Element with id: " + id;
			} else if (isNotEmpty(text)) {
				return "Element with text: " + truncate(text, 50);
			} else if (isNotEmpty(className)) {
				return "Element with className: " + className;
			} else if (isNotEmpty(plceHolder)) {
				return "Element with plceHolder: " + plceHolder;
			}

		} catch (Exception e) {
			logger.error("Unable to descripbe the element" + e.getMessage());

		}

		return "Unable to descripbe the element";

	}

	private boolean isNotEmpty(String value) {
		return value != null && !value.isEmpty();
	}

	private String truncate(String value, int maxLength) {
		if (value == null || value.length() <= maxLength) {
			return value;
		}

		return value.substring(0, maxLength) + "...";
	}

	private void waitForElementtobeClickable(By by) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
			logger.error("Element is not clickable: " + e.getMessage());
		}
	}

	private void waitForElementTobeVisible(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			logger.error("Element is not visible: " + e.getMessage());
		}
	}

//	Utility method to border an element
	public void applyBorder(By by, String color) {
		try {
			WebElement ele = driver.findElement(by);
			String script = "arguments[0].style.border='3px solid " + color + "'";
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript(script, ele);
			logger.info("Applied the border with color " + color + " to element " + getElementDescription(by));
		} catch (Exception e) {
			logger.warn("Failed to apply the border to an element: " + getElementDescription(by));
		}
	}

}
