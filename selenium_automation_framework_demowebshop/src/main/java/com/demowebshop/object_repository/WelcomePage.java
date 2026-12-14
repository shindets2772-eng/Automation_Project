package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {
	WebDriver driver;
	public WelcomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//Login
	@FindBy(linkText = "Log in")
	private WebElement loginLink;
	
	@FindBy(linkText = "john.cena61@gmail.com")
	private WebElement validUserEmailProfileLink;
	
	@FindBy(linkText = "Register")
	private WebElement registerLink;
	
	//Getter
	public WebElement getLoginLink() {
		return this.loginLink;
	}
	
	public WebElement getRegisterLink() {
		return registerLink;
	}

	public WebElement getValidUserEmailProfileLink() {
		return validUserEmailProfileLink;
	}
	
	//Business Logic
	public void clickOnLoginLink() {
		loginLink.click();
	}
	public void clickOnRegisterLink() {
		registerLink.click();
	}

}
