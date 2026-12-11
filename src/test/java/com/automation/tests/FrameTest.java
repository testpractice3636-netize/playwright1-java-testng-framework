package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.FramePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.util.regex.Pattern;

import org.testng.annotations.Test;

public class FrameTest extends BaseTest{
	
	/*
	@Test
	public void openPlaywrightInspector() {
	    Page page = getPage();
	    page.navigate("https://rahulshettyacademy.com/AutomationPractice/");
	    
	    page.pause(); // <-- Opens the Playwright Inspector & "Pick Locator" crosshair automatically!
	}*/
	
	
	@Test
	public void verifyFrameText()
	{
		FramePage frame = new FramePage(getPage());
		
		frame.navigateTo("https://rahulshettyacademy.com/AutomationPractice/");
		
		frame.scrollToIframe();
		/*frame.frameElements();
				
		 assertThat(frame.getMentorshipHeading()).isVisible();
		 assertThat(frame.getMentorshipHeading()).containsText("Mentorship");
		*/ 
		 assertThat(frame.homeTab()).isVisible();
		 /*assertThat(frame.homeTab()).containsText("An Academy");
		 
		 
		 //both 2 below lines works
		//assertThat(frame.getStatTotal("Students")).containsText(Pattern.compile("600,000\\s*\\+"));
		 assertThat(frame.getStatTotal("Students")).hasText(new String[]{"600,000", "+"});

		 assertThat(frame.getStatTotal("Courses")).hasText(new String[]{"30", "+"});
		 assertThat(frame.getStatTotal("Ratings")).hasText(new String[]{"257,000","+"});
		 
		 frame.homeTabJoinNow();
		 assertThat(frame.homeTabJoinNowNextPage()).isVisible();
		 assertThat(frame.homeTabJoinNowNextPage()).containsText("refused to connect.");
			*/
		 frame.scrollToIframe();
		 
		 frame.clickCurrencyToggle();
		 System.out.println("Done....................");

		 
	     //assertThat(frame.getAllAccessHeading()).isVisible();
		 
		 
	
	}

}
