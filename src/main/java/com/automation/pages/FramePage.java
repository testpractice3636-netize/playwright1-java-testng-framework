package com.automation.pages;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.FrameLocator.GetByRoleOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.util.regex.Pattern;
public class FramePage extends BasePage {

	private final Locator iframe;
	private final FrameLocator courses;

	
	public FramePage(Page page)
	{
		super(page);
		this.iframe = page.locator("#courses-iframe");
		this.courses = page.frameLocator("#courses-iframe");

	}
	
	public void scrollToIframe() {
        iframe.scrollIntoViewIfNeeded();
    }
	
	public void frameElements()
	{
		courses.getByRole(AriaRole.NAVIGATION)
	       .getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Mentorship").setExact(true))
	       .locator("visible=true")
	       .click();
		
		/*courses.locator("header, nav")
       .getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Mentorship").setExact(true))
       .locator("visible=true")
       .click();
       */
		 
	}
	
	public Locator homeTab()
	{
		courses.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Home")).locator("visible=true").click();
		 return courses.getByRole(AriaRole.HEADING, new FrameLocator.GetByRoleOptions().setName("An Academy"));
	}
	
	public void homeTabJoinNow()
	{
		courses.locator("a.btn-min-block:has-text('JOIN NOW')").click();

		System.out.println("----------is it clicking?---------");
	}
	 
	public Locator homeTabJoinNowNextPage()
	{
		page.locator("#courses-iframe").hover();
		return courses.locator("#sub-frame-error-details");
	}
	
	
	public Locator getMentorshipHeading() {
        // Single, specific heading element inside the iframe after navigation
       
		return courses.locator("h1").filter(new Locator.FilterOptions()).first();
		 
    }
	
	public Locator getStatTotal(String headingText) {
	    return courses
	            .getByRole(AriaRole.HEADING, new FrameLocator.GetByRoleOptions()
	                    .setName(headingText)
	                    .setExact(true))
	            // .locator("xpath=preceding-sibling::*[1]") --> this line and below both same value
	            .locator("xpath=preceding-sibling::*[contains(@class, 'count-outer')][1]")
	            .locator("span");
	            
	            
	}
	
	public void clickCurrencyToggle() {
		/*Locator toggleContainer = courses.locator("div:has( >input)")
		        .filter(new Locator.FilterOptions().setHasText(Pattern.compile("Rupee|Dollar")))
		        .locator("> input");

	    // Use setForce(true) because custom CSS toggles hide the native <input> behind a styled <span>
	    toggleContainer.locator("input").first();
	    toggleContainer.check(new Locator.CheckOptions().setForce(true));*/
		
		
		 Locator checkbox = courses.locator("div.onoffswitch4 input[type='checkbox']");
		    Locator visibleSwitch = courses.locator("div.onoffswitch4 input[type='checkbox']+label");

		    visibleSwitch.click();
		    assertThat(checkbox).isChecked();
		    
		    
	}
	
	public void courseTab()
	{
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Courses")).click();
	}
	
    /*public void clickBrowseCoursesInFrame() {
        courses.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Browse Courses"))
               .locator("visible=true")
               .click();
    }

    public Locator getAllAccessHeading() {
        return courses.getByRole(AriaRole.LINK,
                new FrameLocator.GetByRoleOptions().setName("All Access Membership"));
    }*/

}
