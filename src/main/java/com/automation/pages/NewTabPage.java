package com.automation.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;

public class NewTabPage extends BasePage{
	
	public NewTabPage(Page page)
	{
		super(page);
	}
	public Page openNewTab() {
	    // Registers the tab/popup listener BEFORE clicking #opentab
	    Page newTab = page.waitForPopup(() -> {
	        page.locator("a#opentab").click();
	    });
	    // Wait until the new tab's DOM is ready before interacting with it
	    newTab.waitForLoadState(LoadState.DOMCONTENTLOADED);
	    return newTab;
	}
	/*
	protected Page openNewTabAndWait(Runnable triggerAction) {
    Page newTab = page.waitForPopup(triggerAction);
    newTab.waitForLoadState(LoadState.DOMCONTENTLOADED);
    return newTab;
}
	*/

}
