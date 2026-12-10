package com.automation.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;

public class BasePage {
    protected Page page;

    public BasePage(Page page) {
        this.page = page;
    }
    
    public void navigateTo(String url) {
        page.navigate(url, new Page.NavigateOptions()
                .setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
    }
}
