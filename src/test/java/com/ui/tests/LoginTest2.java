package com.ui.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;

import com.utility.BrowserUtility;
public class LoginTest2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver wd = new ChromeDriver();
		
		BrowserUtility browserUtility = new BrowserUtility(wd);
		browserUtility.gotoWebsite("http://www.automationpractice.pl/");
		browserUtility.maximizeWindow();
		
		
//		wd.get("http://www.automationpractice.pl/");
//		wd.manage().window().maximize();
		
		
		
		browserUtility.clickOn(signInLinkLocator);
		
		//userName
		By emailTextBoxLocator = By.id("email");
		browserUtility.enterText(emailTextBoxLocator, "nicive8472@etenx.com");
		
		//password
		By passwordTextBoxLocator = By.id("passwd");
		browserUtility.enterText(passwordTextBoxLocator, "password");
		
		//SignIn
		By signInButtonLocator = By.id("SubmitLogin");
		browserUtility.clickOn(signInButtonLocator);
		
		Thread.sleep(5000);
		wd.quit();
	}

}
