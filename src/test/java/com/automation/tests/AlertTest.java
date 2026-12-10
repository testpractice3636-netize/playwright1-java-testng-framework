package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.automation.base.BaseTest;
import com.automation.pages.AlertPage;

public class AlertTest extends BaseTest {

    @Test
    public void verifyAlerts() {
        AlertPage alertPage = new AlertPage(getPage());
        alertPage.navigateTo("https://rahulshettyacademy.com/AutomationPractice/");

        String alertMsg = alertPage.triggerAndAcceptAlert("Test3");
        Assert.assertEquals(alertMsg,
                "Hello Test3, share this practice page and share your knowledge",
                "Alert message text mismatch!");

        String confirmMsg = alertPage.triggerAndDismissConfirm("Test4");
        Assert.assertEquals(confirmMsg,
                "Hello Test4, Are you sure you want to confirm?",
                "Confirm dialog message text mismatch!");
    }
}
