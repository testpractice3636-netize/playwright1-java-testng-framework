package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FirstPlaywrightTest {

	@Test
	public void verifyHerokuTitle()
	{
	try(Playwright playwright = Playwright.create()){
	
	Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
			.setChannel("chrome")
			.setHeadless(false));
	BrowserContext context = browser.newContext();
	Page page = context.newPage();
	
	page.navigate("https://the-internet.herokuapp.com/");
	
	String title = page.title();
	System.out.println(".......Tile........." +page.title());
	Assert.assertEquals(title, "The Internet");
	// Clean teardown in reverse order
    context.close();
    browser.close();
	
	}
	
}
}