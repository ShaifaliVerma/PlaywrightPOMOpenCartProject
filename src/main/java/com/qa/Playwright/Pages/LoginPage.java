package com.qa.Playwright.Pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	
	public Page page;
	
	public LoginPage(Page page) {
	this.page = page;
	}
	

	private String login_Email = "//input[@name = 'email']";
	private String login_Password = "//input[@id = 'input-password']";
	
	private String loginbutton = "//input[@type = 'submit']";
	
	private String forgetPassword = "//div[@class='form-group']//a[text()='Forgotten Password']";
	
	private String  logoutLink = "//a[@class='list-group-item'][text()='Logout']";
	
	public String getLoginPageTitle() {
		
		return page.title();
	}
	
	public boolean checkForgettenPasswordLink() {
		
		return page.isVisible(forgetPassword);
	}
	
	public boolean doLogin(String username, String password) {

		page.fill(login_Email, username);
		page.fill(login_Password, password);
		page.click(loginbutton);
		
		if(page.isVisible(logoutLink)) {
			
			System.out.println("User LoggedIn Successfully");
			return true;
		}
		
		return false;
	}
	
	

}
