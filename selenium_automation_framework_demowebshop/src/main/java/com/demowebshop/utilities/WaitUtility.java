package com.demowebshop.utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {
	WebDriver driver;
	public WaitUtility(WebDriver driver) {
		this.driver = driver;
	}
	//Implicit wait
	public void globalWait(long secondsToWait) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(secondsToWait));
	}
	//elementToBeClickable
	public void waitTillElementIsClickable(long seconsToWait,WebElement target) {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconsToWait));
	wait.until(ExpectedConditions.elementToBeClickable(target));
	}
	//elementToBeVisible
	public void waitTillElementIsVisible(long seconsToWait,WebElement target) {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconsToWait));
	wait.until(ExpectedConditions.visibilityOf(target));
	}

}
