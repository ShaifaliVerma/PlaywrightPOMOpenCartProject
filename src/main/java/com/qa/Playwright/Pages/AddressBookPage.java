package com.qa.Playwright.Pages;

import com.microsoft.playwright.Page;

public class AddressBookPage {

	public Page page;
	
	
	public AddressBookPage(Page page) {
		
		this.page = page;
	}
	
	//AddressBook Locators -----

	private String addressBook = "//a[@class='list-group-item'][text()='Address Book']";
	private String newAddress = "//a[text() = 'New Address']";
	
	private String firstName = "#input-firstname";
	
	private String lastName = "//input[@id = 'input-lastname']";
	
	private String company = "//input[@id = 'input-company']";
	
	private  String addresss1 = "//input[@id = 'input-address-1']";
	
	private String address2 = "//input[@id = 'input-address-2']";
	
	private String city = "//input[@id = 'input-city']";
	
	private String postalCode = "//input[@id = 'input-postcode']";
	
	private String country = "//select[@id = 'input-country']";
	
	private String state = "//select[@id = 'input-zone']";
	
	private String defaultaddress = "//label[normalize-space()='Yes']";
	
	private String continueButton = "//input[@value='Continue']";
	
	private String editButton = "//a[text() = 'Edit']";
	
	private String deleteButton = "(//a[@class='btn btn-danger'][text()='Delete'])[1]";
	
	
//Related Methods/Action----	
	
	
	public void clickonAddressBook() {
		
		page.click(addressBook);
	}
	
	public void clickEditButton() {
		
		page.click(editButton);
	}
	
	public void editFirstName(String editName) {
		
		page.locator(firstName).clear();
		page.fill(firstName, editName);
	}
	
	public void clickDeleteButton() {
		
		page.click(deleteButton);
		page.onDialog(dialog ->{
			
			System.out.println("Confirm message: " + dialog.message());
			dialog.accept();
		});
	}

	public void clickOnNewAddress() {
		
		page.click(newAddress);
	}
	
	public String  getAddressBookTitle() {
		
        return page.title();
		}
	
	public void fillFirstName(String name) {
		
		page.fill(firstName, name);
	}
	
	public void fillLastName(String lName) {
		
		page.fill(lastName, lName);
	}
	
	
	public void fillCompany(String CompanyName) {
		
		page.fill(company, CompanyName);
	
	}
	
	public void fillAddress1(String Address1) {
		
		page.fill(addresss1, Address1);
	}
	
	public void fillAddress2(String Address2) {
		
		page.fill(address2, Address2);
	}
	
	public void fillCity(String cityName) {
		
		page.fill(city, cityName);
	}
	
	public void fillPostalCode(String postCodeNo) {
		
		page.fill(postalCode, postCodeNo);
	}
	
	
	public void selectCountry(String countryvalue) {
		
		/*
		 * Locator countryDropdown = page.locator("#input-country");
		 * countryDropdown.waitFor(new Locator.WaitForOptions()
		 * .setState(WaitForSelectorState.VISIBLE));
		 * 
		 * page.selectOption(country, new SelectOption().setValue(countryvalue));
		 */
		
		page.locator(country).selectOption(countryvalue);
	}
	
	public void selectState(String stateName) {
		
		page.locator(state).selectOption(stateName);
		
		//page.selectOption(state, new SelectOption().setValue(stateName));
	}
	
	public void selectDefaultaddress() {
		
		page.click(defaultaddress);
	}
	
	public void clickContinueButton() {
		
		page.click(continueButton);
	}
}
