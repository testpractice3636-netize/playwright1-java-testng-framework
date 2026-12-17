package com.automation.rsa.pages;

import java.util.Map;

import com.automation.pages.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class RSALoginPage extends BasePage {
	
	private final Locator registerHere;
	public RSALoginPage(Page page)
	{
		super(page);
		this.registerHere =page.getByText("Register here");
	//page.locator("a", new Page.LocatorOptions().setHasText("Register here")); 
				
	}

	public void registerLink()
	{
		registerHere.click();
	}
	public Locator registerAccount_page()
	{
		return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Register").setExact(true));
	}
	public void registerAccount_FillPersonalDetails(Map<String, String> input)
	{
		page.getByPlaceholder("First Name").fill(input.getOrDefault("FirstName", ""));
		page.getByPlaceholder("Last Name").fill(input.getOrDefault("LastName", ""));
		page.getByPlaceholder("email@example.com").fill(input.getOrDefault("Email", ""));
		page.getByPlaceholder("enter your number").fill(input.getOrDefault("Phone", ""));
	}
	
	public void registerAccount_SelectOccupationAndGender(Map<String, String> input)
	{
		Locator occupation = page.locator("select[formcontrolname='occupation']");
		occupation.selectOption(input.get("Occupation"));
	    
		page.getByLabel(input.get("Gender"), new Page.GetByLabelOptions().setExact(true)).check();
	}
	
	public Locator registerAccount_SetPasswordsAndAcceptTerms(Map<String, String> input)
	{
		page.getByPlaceholder("Passsword", new Page.GetByPlaceholderOptions().setExact(true)).fill(input.get("Password"));
		page.getByPlaceholder("Confirm Passsword" ,new Page.GetByPlaceholderOptions().setExact(true)).fill(input.get("Confirm Password"));
		Locator ageCheck = page.locator("div.mb-2>div.col-md-1>input[formcontrolname='required']");
		ageCheck.check();
		return ageCheck;
	}
	
	public Locator registerAccount_Submit()
	{
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Register")).click();
		
		return page.locator("h1.headcolor");
	}
	
	public Locator getToastMessage() {
	    return page.locator("#toast-container");
	}
	
	public Locator getValidationMsg(String expectedErrorText)
	{
		return page.locator(".invalid-feedback")
			.filter(new Locator.FilterOptions().setHasText(expectedErrorText));
	}
	
	public Locator getErrorForField(String placeholder) {
	    return page.locator("div.form-group")
	               .filter(new Locator.FilterOptions().setHas(page.getByPlaceholder(placeholder)))
	               .locator(".invalid-feedback");
	}
	
}
