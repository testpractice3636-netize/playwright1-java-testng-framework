package com.automation.rsa.pages;

import com.automation.pages.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class MyCartPage extends BasePage {
	
	private final Locator product;
	private final Locator checkout;
	private final Locator cart;
	
	public MyCartPage(Page page)
	{
		super(page);
		this.product = page.locator("div.cart ul li");
		this.checkout = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Checkout"));
		//this.cart=page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cart");
		this.cart= page.locator("button[routerlink*='cart']");
		
	}
	
	public Locator ProductsInCart(String productname)
	{
		return product.getByRole(AriaRole.HEADING, new Locator.GetByRoleOptions().setName(productname));
	}
	public void cartClick()
	{
		cart.click();
	}
	public void Checkout()
	{
		checkout.click();
	}
	public String removeProduct(String productname)
	{
		String cartBadgebeforeremove = cart.locator("label").textContent();
		product.filter(new Locator.FilterOptions().setHasText(productname))
				.locator("button.btn-danger").click();
		String cartBadgeafterremove = cart.locator("label").textContent();
		if (Integer.parseInt(cartBadgebeforeremove) < Integer.parseInt(cartBadgeafterremove))
			throw new IllegalArgumentException("Cart badge value not updated");
		return cartBadgeafterremove;
	}

	public Locator paymentPageLanding()
	{
		return page.getByText(" Payment Method ");
	}
}
