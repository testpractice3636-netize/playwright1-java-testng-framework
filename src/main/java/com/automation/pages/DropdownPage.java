package com.automation.pages;

import java.util.regex.Pattern;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class DropdownPage extends BasePage {

    private final Locator autoSuggestInput;
    private final Locator autoSuggestOptions;

    public DropdownPage(Page page) {
        super(page);
        this.autoSuggestInput = page.locator("#autocomplete");
        // jQuery UI appends .ui-menu-item outside <fieldset> at the bottom of <body>!
        this.autoSuggestOptions = page.locator(".ui-menu-item div");
    }

    public void selectAutoSuggestCountry(String partialText, String exactCountry) {
   	 // 1. Click to focus the input, then type sequentially
        autoSuggestInput.click();
        autoSuggestInput.pressSequentially(partialText, new Locator.PressSequentiallyOptions().setDelay(100));

        // 2. Match exact visible text (automatically trims whitespace & avoids div/li structure assumptions)
        page.locator("li.ui-menu-item")
            .getByText(exactCountry, new Locator.GetByTextOptions().setExact(true))
            .click();
        /*
        autoSuggestOptions
                .filter(new Locator.FilterOptions()
                        .))
                .click(); */
    }

    public Locator getAutoSuggestInput() {
        return autoSuggestInput;
    }
}
