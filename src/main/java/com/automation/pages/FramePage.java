package com.automation.pages;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.FrameLocator.GetByRoleOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.util.List;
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
	
	public void homeTab()
	{
		courses.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Home")).locator("visible=true").click();
		
	}
	public Locator homeTabHeading()
	{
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
	
	public void openCoursesTab()
	{
		courses.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Courses").setExact(true)).locator("visible=true").click();
	}
	
   public void courseTabSearch(String cName) {
	   
       courses.getByPlaceholder("Search product names").fill(cName);
    }
   
   public Locator courseTabSearchResult(String courseName)
   {
	   return courses.locator("h2")
               .filter(new Locator.FilterOptions().setHasText(courseName));
   }
   
   public void courseTabDropdown(String authorName, String sortOption, String productType)
    {
	   Locator authorFilter = courses.locator("#heap_author-filter").locator("visible=true");
       authorFilter.click();
       courses.getByRole(AriaRole.OPTION,
               new FrameLocator.GetByRoleOptions().setName(authorName).setExact(true)).click();
       assertThat(authorFilter).containsText(authorName); // Wait for React state settle!

       // 2. Sort Dropdown
       Locator sortFilter = courses.locator("#heap_product-sort").locator("visible=true");
       sortFilter.click();
       courses.getByRole(AriaRole.OPTION,
               new FrameLocator.GetByRoleOptions().setName(sortOption).setExact(true)).click();
       assertThat(sortFilter).containsText(sortOption);

       // 3. Product Type Filter (Fixed missing '#'!)
       Locator typeFilter = courses.locator("#heap_product-type-filter").locator("visible=true");
       typeFilter.click();
       courses.getByRole(AriaRole.OPTION,
               new FrameLocator.GetByRoleOptions().setName(productType).setExact(true)).click();
       assertThat(typeFilter).containsText(productType);
	   
	   /*courses.locator("#heap_author-filter").click();
       courses.getByRole(AriaRole.OPTION,
               new FrameLocator.GetByRoleOptions().setName(authorName).setExact(true))
              .click();
       assertThat(authorFilter).containsText(authorName); // Wait for React state settle!

       courses.locator("#heap_product-sort").locator("visible=true").click();
       
       courses.getByRole(AriaRole.OPTION, new FrameLocator.GetByRoleOptions().setName("Name (A-Z)").setExact(true)).click();
       
       
       courses.locator("#heap_product-type-filter").locator("visible=true").click();
       
       courses.getByRole(AriaRole.OPTION, new FrameLocator.GetByRoleOptions().setName("Course").setExact(true)).click();
	
       return courses.locator("#heap_author-filter");*/
   }
   
   public Locator courseTabDropdownResult(String fil2)
   {
	   return courses.locator("h2")
	           .filter(new Locator.FilterOptions().setHasText(fil2));
   }
   public List<String> getAllAuthorOptions() {
       courses.locator("#heap_author-filter").locator("visible=true").click();
       return courses.getByRole(AriaRole.OPTION).allTextContents();
   }
   
   public Locator more()
   {
	   Locator moreList = courses.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("More"));
	   moreList.hover();
	   
	   //above working but below not working
	   Page aboutUsTab = page.waitForPopup(() -> {
	   courses.getByRole(AriaRole.LINK,new FrameLocator.GetByRoleOptions().setName("About us").setExact(true))
	   .locator("visible=true")
	   .click();
	   });
	   try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   aboutUsTab.waitForLoadState();
	  return aboutUsTab.getByText("1M+",new Page.GetByTextOptions().setExact(true));
	   
   }
   public void practiceTab()
   {
	   courses.getByRole(AriaRole.NAVIGATION)
	   			.getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Practice").setExact(true)).click();
   }
   public void practice(String name, String email)
   {
	   courses.getByPlaceholder("Your Name*").fill(name);
	   courses.getByPlaceholder("Your Email*").fill(email);
	   courses.locator("#agreeTerms").check();
	   courses.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Submit").setExact(true)).click();
	   
   }
   public String getEmailValidationTooltip() {
       return courses.getByPlaceholder("Your Email*")
                     .evaluate("el => el.validationMessage")
                     .toString();
   }
}
