package com.demowebshop.utilities;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WebDriverUtility {
	WebDriver driver;
	public WebDriverUtility(WebDriver driver) {
		this.driver = driver;
	}
	//Maximize the browser window
	public void maximizeBrowser() {
		driver.manage().window().maximize();
	}
	//Terminate the browser
	public void quitBrowser() {
		driver.quit();
	}
	//Open application
	public void openApplication(String url) {
		driver.get(url);
	}
	//Fetch title
	public String fetchCurrentTitle() {
		return driver.getTitle();
	}
	//Fetch URL
	public String fetchCurrentUrl() {
		return driver.getCurrentUrl();
	}
	//Fetch window handle
	public String fetchWindowHandle() {
		return driver.getWindowHandle();
	}
	//Fetch window handles
	public Set<String> fetchWindowHandles() {
		return driver.getWindowHandles();
	}
	//Navigate to new application
	public void navigateToApplication(String url) {
		driver.navigate().to(url);
	}
	//Refresh the page
	public void reloadTheCurrentPage() {
		driver.navigate().refresh();
	}
	//Handle the new window
	public void switchToNewTab(String pageTitle) {
		for (String winId : driver.getWindowHandles()) {
			driver.switchTo().window(winId);
			if (driver.getTitle().contains(pageTitle)) {
				break;
			}
		}
	}
		
	
}
