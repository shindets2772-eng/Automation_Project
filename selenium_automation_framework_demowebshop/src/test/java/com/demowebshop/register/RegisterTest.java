package com.demowebshop.register;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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

import com.demowebshop.object_repository.RegisterPage;
import com.demowebshop.object_repository.RegisterResultPage;
import com.demowebshop.object_repository.WelcomePage;
import com.demowebshop.utilities.BaseClass;
import com.demowebshop.utilities.DataProviderImplementation;
import com.demowebshop.utilities.ExcelUtility;
import com.demowebshop.utilities.FileUtility;
import com.demowebshop.utilities.FrameworkConstants;
import com.demowebshop.utilities.JavaUtility;
import com.demowebshop.utilities.WaitUtility;
import com.demowebshop.utilities.WebDriverUtility;

public class RegisterTest extends BaseClass{
	@Test(groups = {"Regression","Smoke"})
	public void registerAsNewUser() throws FileNotFoundException, IOException {
		JavaUtility ju = new JavaUtility();
		//Read the data from Excel file
		ExcelUtility eu = new ExcelUtility();
		String gender = eu.readCellData("UserRegistration", 1, 0);
		String firstName = eu.readCellData("UserRegistration", 1, 1);
		String lastName = eu.readCellData("UserRegistration", 1, 2);
		String emailA = eu.readCellData("UserRegistration", 1, 3);
		String emailB = eu.readCellData("UserRegistration", 1, 4);
		String password = eu.readCellData("UserRegistration", 1, 5);
		WelcomePage wp = new WelcomePage(driver);
		RegisterPage rp = new RegisterPage(driver);
		RegisterResultPage rrp = new RegisterResultPage(driver);
		wu.openApplication(url);
		rp.registerAsNewUser(gender, firstName, lastName, emailA, ju.getRandomNo(), emailB, password);
		Assert.assertTrue(rrp.getRegistrationSuccessMessage().isDisplayed());
		Reporter.log("Test case: Passed", true);
	}
	@Test(dataProvider = "RegistrationData", dataProviderClass = DataProviderImplementation.class)
	public void registerMultipleNewUser(String gender, String firstName, String lastName, String emailA, String emailB, String password) {
		JavaUtility ju = new JavaUtility();
		WelcomePage wp = new WelcomePage(driver);
		RegisterPage rp = new RegisterPage(driver);
		RegisterResultPage rrp = new RegisterResultPage(driver);
		wp.clickOnRegisterLink();
		rp.registerAsNewUser(gender, firstName, lastName, emailA, ju.getRandomNo(), emailB, password);
		Assert.assertTrue(rrp.getRegistrationSuccessMessage().isDisplayed());
	}
	
}
