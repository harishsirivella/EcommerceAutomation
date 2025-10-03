package com.ui.pages;

import org.openqa.selenium.By;

import com.constants.Browser;
import static com.constants.Env.*;
import com.utility.BrowserUtility;
import com.utility.JSONUtility;

import static com.utility.PropertiesUtil.*;

public class HomePage extends BrowserUtility{
	
	public HomePage(Browser browserName) {
		super(browserName);  //Super keyword is to call parent class constructor from the child class constructor
//		gotoWebsite(readProperty(QA, "URL")); // read data from properties file
		gotoWebsite(JSONUtility.readJSON(QA)); // read data from json file
		maximizeWindow();
	}

	private static final By SIGN_IN_LINK_LOCATOR = By.xpath("//a[@class=\"login\"]"); //class variable
	//no create an object
	
	//  Page Functions  No void return type.
		public LoginPage gotoLoginPage() {
		clickOn(SIGN_IN_LINK_LOCATOR);
		LoginPage loginPage = new LoginPage(getDriver());
		return loginPage;
		
	}
}
