package com.automation.rsa.tests;

import com.automation.base.BaseTest;
import com.automation.rsa.pages.CatalogPage;
import com.automation.rsa.pages.CheckoutPage;
import com.automation.rsa.pages.MyCartPage;
import com.automation.utils.ConfigReader;
import com.microsoft.playwright.Locator;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.testng.Assert.assertEquals;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;


public class CatalogTest extends BaseTest{
	 @Override
	protected boolean useAuth() 
	{ 
		return true; 
	}
	@Test
	public void verifyAddToCart()
	{
		CatalogPage catalog = new CatalogPage(getPage());
		catalog.navigateTo(ConfigReader.getUrl());
		assertThat(catalog.catalogHeader()).isVisible();
		System.out.println("------------header done------------");
		catalog.addToCart("ZARA COAT 3");
		catalog.addToCart("IPHONE 13 PRO");
		assertThat(catalog.toastMessage()).containsText("Product Added To Cart");
		
		assertThat(catalog.cartEntry()).containsText("2");
		System.out.println("------------added------------");
		
		
		MyCartPage cart = new MyCartPage(getPage());
		//cart.navigateTo(ConfigReader.getUrl());
		cart.cartClick();
		assertThat(cart.ProductsInCart("ZARA COAT 3")).isVisible();
		String chk = cart.removeProduct("IPHONE 13 PRO");
		System.out.println("...........cart badge---------"+chk);
		assertEquals(chk,"2");
		cart.Checkout();
		assertThat(cart.paymentPageLanding()).isVisible();
		
		
		CheckoutPage checkout = new CheckoutPage(getPage());
		
		Map<String, String> input = new HashMap<>();
		input.put("CVV Code", "CVV Code");
		input.put("Name On Card", "Name on Card ");
		input.put("CVVCode", "234");
		input.put("NameOnCard", "TestDec");
		
		checkout.fillPaymentDetails(input);
		checkout.getOrderSuccessHeading();
		System.out.println("...........order place.........");
		
		checkout.placeOrder();
		
		List<String> orderIds = checkout.getOrderIds();
		Assert.assertFalse(orderIds.isEmpty(), "Expected at least one generated Order ID");

		for (String id : orderIds) {
		    Assert.assertTrue(id.matches("^[a-fA-F0-9]{24}$"),
		            "Unexpected Order ID format: " + id);
		}

		checkout.openOrderHistory();
		assertThat(checkout.getOrderSuccessHeading()).isVisible();
		
		for (String id : orderIds) {
		    assertThat(checkout.orderRowFor(id)).isVisible();
		}	
	System.out.println("-------------completed------------------");
}
}