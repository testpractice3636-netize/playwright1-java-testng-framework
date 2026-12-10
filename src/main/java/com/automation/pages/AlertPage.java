package com.automation.pages;

import java.util.concurrent.atomic.AtomicReference;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AlertPage extends BasePage {

    private final Locator nameInput;
    private final Locator alertButton;
    private final Locator confirmButton;

    public AlertPage(Page page) {
        super(page);
        this.nameInput = page.locator("#name");
        this.alertButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Alert"));
        this.confirmButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm"));
    }

    public String triggerAndAcceptAlert(String name) {
        AtomicReference<String> dialogMessage = new AtomicReference<>();

        // onceDialog unregisters automatically after handling 1 dialog!
        page.onceDialog(dialog -> {
            dialogMessage.set(dialog.message());
            dialog.accept();
        });

        nameInput.fill(name);
        alertButton.click();
        return dialogMessage.get();
    }

    public String triggerAndDismissConfirm(String name) {
        AtomicReference<String> dialogMessage = new AtomicReference<>();

        page.onceDialog(dialog -> {
            dialogMessage.set(dialog.message());
            dialog.dismiss(); // Tests Cancel/Dismiss on a Confirm box
        });

        nameInput.fill(name);
        confirmButton.click();
        return dialogMessage.get();
    }
}
