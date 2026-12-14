package com.demowebshop.login;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.demowebshop.object_repository.LoginPage;
import com.demowebshop.object_repository.WelcomePage;
import com.demowebshop.utilities.BaseClass;
import com.demowebshop.utilities.FileUtility;
import com.demowebshop.utilities.FrameworkConstants;
import com.demowebshop.utilities.JavaUtility;
import com.demowebshop.utilities.WaitUtility;
import com.demowebshop.utilities.WebDriverUtility;

public class LoginTest extends BaseClass {
	@Test(groups = {"Smoke"})
	public void loginAsValidUser() throws FileNotFoundException, IOException {
		JavaUtility ju = new JavaUtility();	
		WelcomePage wp = new WelcomePage(driver);
		LoginPage lp = new LoginPage(driver);
		//Click on Login link
		wp.clickOnLoginLink();
		//Enter Login details
		lp.logionAsValidUser(validEmail, validPassword);
		//Verify user is logged-in
		Assert.assertTrue(wp.getValidUserEmailProfileLink().isDisplayed());
		Reporter.log("Test case: Passed", true);
	}
}
