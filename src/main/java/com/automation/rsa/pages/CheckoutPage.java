package com.automation.rsa.pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.automation.pages.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class CheckoutPage extends BasePage {
	

	private final Locator cvvAndName;

	private final Locator country;
	

	
	public CheckoutPage(Page page)
	{
		super(page);

		this.cvvAndName=page.locator("div.field");
		this.country = page.getByPlaceholder("Select Country");
		
	}

	public Locator getInputByLabel(String input)
	{
		return cvvAndName.filter(new Locator.FilterOptions().setHasText(input)).locator("input");
	}
	public void fillPaymentDetails(Map<String, String> input)
	{
		getInputByLabel(input.get("CVV Code")).fill(input.get("CVVCode"));
		getInputByLabel(input.get("Name On Card")).fill(input.get("NameOnCard"));
		country.pressSequentially("ind", new Locator.PressSequentiallyOptions().setDelay(100));
		page.locator(".ta-results button").getByText("India", new Locator.GetByTextOptions().setExact(true))
	    .click();		
	}
	public void placeOrder()
	{
		page.locator(".action__submit").click();
	}
	
	public Locator getOrderSuccessHeading() {
        return page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Thankyou for the order."));
    }
	public List<String> getOrderIds() {
	    Locator orderIdLabels = page.locator(".em-spacer-1 label.ng-star-inserted");
	    page.waitForCondition(() -> !readCleanOrderIds(orderIdLabels).isEmpty());
	    return readCleanOrderIds(orderIdLabels);
	}

	private List<String> readCleanOrderIds(Locator orderIdLabels) {
	    List<String> rawTexts = orderIdLabels.allTextContents();
	    List<String> cleaned = new ArrayList<>();
	    for (int i = 0; i < rawTexts.size(); i++) {
	        String id = rawTexts.get(i).replace("|", "").trim();
	        if (!id.isEmpty()) {
	            cleaned.add(id);
	        }
	    }
	    return List.copyOf(cleaned);
	}

	public void openOrderHistory() {
	    page.locator("button[routerlink*='myorders']").click();
	}
	
	public Locator orderRowFor(String orderId) {
	    return page.locator("tbody tr")
	            .filter(new Locator.FilterOptions().setHasText(orderId));
	}

	

	
	
}
