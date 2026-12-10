package com.automation.tests;

import org.testng.annotations.Test;
import com.automation.base.BaseTest;
import com.automation.pages.DropdownPage;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DropdownTest extends BaseTest {

    @Test
    public void verifyAutoSuggestDropdown() {
        DropdownPage dropdownPage = new DropdownPage(getPage());

        dropdownPage.navigateTo("https://rahulshettyacademy.com/AutomationPractice/");

        dropdownPage.selectAutoSuggestCountry("Ind", "India");

        assertThat(dropdownPage.getAutoSuggestInput()).hasValue("India");
    }
}
