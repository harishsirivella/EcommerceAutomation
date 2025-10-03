package com.ui.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.ui.pages.HomePage;
import com.ui.pages.LoginPage;
public class LoginTestOLD {

	public static void main(String[] args) throws InterruptedException {
		WebDriver wd = new ChromeDriver();
		HomePage homePage = new HomePage(wd);
		LoginPage loginPage = homePage.gotoLoginPage();
		loginPage.doLoginWith("nicive8472@etenx.com", "password");
		
		
		Thread.sleep(5000);
//		wd.quit();
	}

}
