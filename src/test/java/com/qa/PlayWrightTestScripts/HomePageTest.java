package com.qa.PlayWrightTestScripts;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.Playwright.constants.Constants;
import com.qa.PlaywrightBaseTestClass.BaseClass;

@Test
public class HomePageTest extends BaseClass {
	
	@Test(priority = 1)
	public void HomePageTitleTest() {
		
		String actualPageTitle = homePage.getHomePageTitle();
		Assert.assertEquals(actualPageTitle, Constants.HOME_PAGE_TITLE, "Home Page Title not matching");
		
	}
	@Test(priority = 2)
	public void searchHomePageURL() {
		
		String homePageUrl = homePage.getPageUrl();
		Assert.assertEquals(homePageUrl, prop.getProperty("url") , "Url not matching" );
	}

	@DataProvider
	public Object[][] productData() {
		
		return new Object[][] {
			
			{"macBook"},
			{"imac"},
			{"Samsung"}
			
		};
	}
	
	
	@Test(dataProvider = "productData", priority = 3)
	public void searchHomePageItem(String productName) {
		
		String actualSearchProduct = homePage.enterSearchBox(productName);
		Assert.assertEquals(actualSearchProduct, "Search - "+productName, "Search Product not matching");
	}



}
