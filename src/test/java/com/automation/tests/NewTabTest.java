package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.NewTabPage;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.util.regex.Pattern;

import org.testng.annotations.Test;
public class NewTabTest extends BaseTest{
	
	@Test
	public void verifyNewTab() {
	    NewTabPage tabPage = new NewTabPage(getPage());
	    tabPage.navigateTo("https://rahulshettyacademy.com/AutomationPractice/");

	    Page childTab = tabPage.openNewTab();

	    // Assert on the child tab directly (no switchTo().window() needed!)
	    assertThat(childTab).hasURL(Pattern.compile(".*qaclickacademy\\.com.*"));

	    // Close only the child tab; parent getPage() remains untouched
	    childTab.close();
	    assertThat(getPage()).hasTitle("Practice Page");
	}


}
