package com.demowebshop.utilities;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.demowebshop.object_repository.LoginPage;
import com.demowebshop.object_repository.WelcomePage;

public class BaseClass {
	public static WebDriver driver;
	public WebDriverUtility wu;
	public String browserName;
	public String url;
	public String validEmail;
	public String validPassword;
	@BeforeSuite
	public void configBeforeSuite() {
		System.out.println("Initializing Suite execution");
	}
	@BeforeTest
	public void configBeforeTest() {
		System.out.println("Initializing Test execution");
	}
	@BeforeClass(alwaysRun = true)
	public void configBeforeClass() throws FileNotFoundException, IOException {
		System.out.println("Initializing Test Class execution");
		//Read common data
		FileUtility fu = new FileUtility();
		browserName = fu.readKeyValue(FrameworkConstants.propertiesFilePath,"browser");
		url = fu.readKeyValue(FrameworkConstants.propertiesFilePath,"applicationUrl");
		validEmail = fu.readKeyValue(FrameworkConstants.propertiesFilePath,"email");
		validPassword = fu.readKeyValue(FrameworkConstants.propertiesFilePath,"password");
	}
	@BeforeMethod(alwaysRun = true)
	public void configBeforeMethod() {
		System.out.println("Initializing Test Method execution");
		//Launch browser
		if (browserName.contains("chrome")) {
			driver = new ChromeDriver();
		} else if (browserName.contains("edge")) {
			driver = new EdgeDriver();
		} else if (browserName.contains("firefox")) {
			driver = new FirefoxDriver();
		}
		wu = new WebDriverUtility(driver);
		WaitUtility wtu = new WaitUtility(driver);
		//Maximize browser
		wu.maximizeBrowser();
		//Implicit wait
		wtu.globalWait(10);
		//Navigate to application
		wu.openApplication(url);
	}
	@AfterMethod(alwaysRun = true)
	public void configAfterMethod() {
		System.out.println("Terminating Test Method execution");
		//Quit browser
		wu.quitBrowser();
	}
	@AfterClass
	public void configAfterClass() {
		System.out.println("Terminating Test Class execution");
	}
	@AfterTest
	public void configAfterTest() {
		System.out.println("Terminating Test execution");
	}
	@AfterSuite
	public void configAfterSuite() {
		System.out.println("Terminating Suite execution");
	}
	
}
