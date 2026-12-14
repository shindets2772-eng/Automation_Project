package com.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SampleBaseClass {
	public WebDriver driver;
	@Parameters("browser")
	@BeforeMethod
	public void configBeforeMethod(String browser) {
		System.out.println("Initializing Test Method execution");
		if (browser.contains("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.contains("edge")) {
			driver = new EdgeDriver();
		}
	}
	@AfterMethod
	public void configAfterMethod() {
		System.out.println("Terminating Test Method execution");
		driver.quit();
	}
}
