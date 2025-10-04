package com.ui.tests;

import static org.testng.Assert.assertEquals;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.constants.Browser;
import com.ui.pages.HomePage;
import com.ui.pojo.User;

public class LoginTest {
	HomePage homePage;

	@BeforeMethod(description = "Launch web browser")
	public void setup() {
		homePage = new HomePage(Browser.CHROME);
	}

	@Test(description = "Verify valid user login", groups = { "Sanity", "Regression" }, dataProviderClass = com.ui.dataproviders.LoginDataProvider.class, dataProvider = "LoginTestDataProvider")
	public void loginTest(User user) throws InterruptedException {
		assertEquals(homePage.gotoLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(),
				"Rahul Test");
		Thread.sleep(5000);
	}

	@Test(description = "Verify valid user login", groups = { "Sanity", "Regression" }, dataProviderClass = com.ui.dataproviders.LoginDataProvider.class, dataProvider = "LoginTestCSVDataProvider")
	public void loginTestCSV(User user) throws InterruptedException {
		assertEquals(homePage.gotoLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(),
				"Rahul Test");
		Thread.sleep(5000);
	}
}
