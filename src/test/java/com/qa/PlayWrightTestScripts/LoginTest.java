package com.qa.PlayWrightTestScripts;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.Playwright.constants.Constants;
import com.qa.PlaywrightBaseTestClass.BaseClass;

public class LoginTest extends BaseClass {

	@Test(priority = 1)
	public void loginPageNavigationTest() {
		
		homePage.clickOnMyAccount();
		loginPage= homePage.navigateToLoginPage();
		String actualLoginPageTitle = loginPage.getLoginPageTitle();
		Assert.assertEquals(actualLoginPageTitle, Constants.LOGIN_PAGE_TITLE, "Login Page Title not matching");		
		
	}
	
	@Test(priority = 2)
	public void checkForgetLinkVisibility() {
		
		Assert.assertTrue(loginPage.checkForgettenPasswordLink(), "ForgetPassword Link is not visible");
	}

	@Test(priority = 3)
	public void appLogin() {
		
		loginPage.doLogin(prop.getProperty("username").trim(), prop.getProperty("password").trim());
	}

}
