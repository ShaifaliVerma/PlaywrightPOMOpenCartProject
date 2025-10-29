package com.qa.PlaywrightBaseTestClass;

import java.util.Properties;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.microsoft.playwright.Page;
import com.qa.PlayWrightFactory.PlaywrightFactory;
import com.qa.Playwright.Pages.AddressBookPage;
import com.qa.Playwright.Pages.HomePage;
import com.qa.Playwright.Pages.LoginPage;

public class BaseClass {
	
	PlaywrightFactory pf;
	protected HomePage homePage;
	protected LoginPage loginPage;
	
	protected AddressBookPage addressBookPage;

	Page page;
	
	protected Properties prop;
	
	@BeforeTest
	public void setupMethod() {
		
		pf = new PlaywrightFactory();
		
		prop = pf.init_prop();
		page = pf.initBrowser(prop);
		
		homePage = new HomePage(page);	
		addressBookPage = new AddressBookPage(page);
	}
	
	
	@AfterTest
	void tearDownMethod() {
		page.context().browser().close();
		
	}
	

}
