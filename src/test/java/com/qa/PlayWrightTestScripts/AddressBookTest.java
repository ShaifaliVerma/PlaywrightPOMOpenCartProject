package com.qa.PlayWrightTestScripts;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.Playwright.constants.Constants;
import com.qa.PlaywrightBaseTestClass.BaseClass;

public class AddressBookTest extends BaseClass {
	
	
	@Test(priority = 1)
	public void loginPageNavigatiion() {
		
		homePage.clickOnMyAccount();
		loginPage= homePage.navigateToLoginPage();
	}


	@Test(priority = 2)
   public void appLogin() {
		
		loginPage.doLogin(prop.getProperty("username").trim(), prop.getProperty("password").trim());
	}

	@Test(priority = 3)
	public void navigationToAddressBook() {
		
		addressBookPage.clickonAddressBook();
		addressBookPage.clickOnNewAddress();		
		String actualAddressBookTitle = addressBookPage.getAddressBookTitle();
		Assert.assertEquals(actualAddressBookTitle, Constants.ADDRESSBOOK_PAGE_TITLE, "Address Book Title not matching");
	}
	
	@Test(priority = 4)
	public void addAddressBook() {
		
		addressBookPage.fillFirstName(Constants.ADDRESSBOOK_PAGE__FIRSTNAME);
		addressBookPage.fillLastName(Constants.ADDRESSBOOK_PAGE__LASTNAME);
		addressBookPage.fillCompany(Constants.ADDRESSBOOK_PAGE__COMPANY);
		addressBookPage.fillAddress1(Constants.ADDRESSBOOK_PAGE__ADDRESS1);
		addressBookPage.fillAddress2(Constants.ADDRESSBOOK_PAGE__ADDRESS2);
		addressBookPage.fillCity(Constants.ADDRESSBOOK_PAGE__CITY);
		
		addressBookPage.fillPostalCode(Constants.ADDRESSBOOK_PAGE__POSTCODE);
		addressBookPage.selectCountry(Constants.ADDRESSBOOK_PAGE__COUNTRY);
		addressBookPage.selectState(Constants.ADDRESSBOOK_PAGE__STATE);
		addressBookPage.selectDefaultaddress();
		
		addressBookPage.clickContinueButton();		
	}
	
	@Test(priority = 5)
	public void editAddressBook() {
		
		addressBookPage.clickEditButton();
		addressBookPage.editFirstName(Constants.ADDRESSBOOK_PAGE__FIRSTEDITNAME);
		addressBookPage.clickContinueButton();
	}
	
	@Test(priority = 6)
	public void deleteAddressBook() {
		
		addressBookPage.clickDeleteButton();
	}
	
}
