package com.qa.Playwright.Pages;

import com.microsoft.playwright.Page;

public class HomePage {
	
	private Page page;
	
	//Constructor----
	public HomePage(Page page) {
		this.page = page;
		
	}
	
	//Locator of the Page --
	private String search = "//input[@name = 'search']";
	private String searchIcon = "//button[@class='btn btn-default btn-lg']";
	private String searchHeaderContent = "//div[@id = 'content']//h1";
	
	private String myAccount = "//span[text() = 'My Account']";
	private String loginButton = "//a[text() = 'Login']";


	
//Methods/Actions
	
	public String getHomePageTitle() {
		
		String pagetitle = page.title();
		System.out.println("Home Page Title would be: "+pagetitle);
		return pagetitle;
	}
	
	public String getPageUrl() {
		
		String pageUrl = page.url();
		System.out.println("Page Url: "+pageUrl);
		return pageUrl;
	}
	
	public String enterSearchBox(String productName) {
		
	    page.fill(search, productName);
		page.click(searchIcon);
		String headerContent = page.textContent(searchHeaderContent);
		System.out.println("Header Content: "+headerContent);
		return headerContent;
	}
	
	
	public LoginPage navigateToLoginPage() {
		
		page.click(loginButton);
		return new LoginPage(page);
	}
	
	public void clickOnMyAccount() {
		
		page.click(myAccount);
	}
}
