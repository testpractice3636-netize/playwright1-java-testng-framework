package com.automation.rsa.pages;

import com.automation.pages.BasePage;
import com.fasterxml.jackson.databind.deser.Deserializers.Base;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class CatalogPage extends BasePage{
	
	private final Locator catalogLanding;
	private final Locator product;
	private final Locator cart;
public CatalogPage(Page page)
{
	super(page);
	this.catalogLanding = page.locator("h3");
	this.product=page.locator(".card-body");
	this.cart=page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cart"));
}

public Locator catalogHeader()
{
	return catalogLanding.getByText("Automation");
}
public void addToCart(String productName)
{
	Locator targetCard = product.filter(new Locator.FilterOptions().setHasText(productName));
	//targetCard.getByRole(AriaRole.BUTTON).getByText("Add To Cart").click();
	targetCard.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Add To Cart")).click();
	//targetCard.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName(" Add To Cart")).click();
}
public Locator cartEntry()
{
	return cart.locator("label");
}
public Locator toastMessage()
{
	return page.locator("#toast-container");
}
}
