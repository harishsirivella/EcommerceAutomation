package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utility.BrowserUtility;

public class LoginPage extends BrowserUtility{
	
	private static final By EMAIL_TEXT_BOX_LOCATER = By.id("email");
	private static final By PASSWORD_TEXT_BOX_LOCATER = By.id("passwd");
	private static final By LOGIN_BUTTON_LOCATER = By.id("SubmitLogin");

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	public MyAccountPage doLoginWith(String email, String password) {
		enterText(EMAIL_TEXT_BOX_LOCATER, email);
		enterText(PASSWORD_TEXT_BOX_LOCATER, password);
		clickOn(LOGIN_BUTTON_LOCATER);
		MyAccountPage myAccountPage = new MyAccountPage(getDriver());
		return myAccountPage;
	}
	

	
}
