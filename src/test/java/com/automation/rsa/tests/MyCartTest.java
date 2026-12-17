package com.automation.rsa.tests;

import com.automation.base.BaseTest;
import com.automation.rsa.pages.MyCartPage;
import com.automation.utils.ConfigReader;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;
public class MyCartTest extends BaseTest{
	
	 @Override
		protected boolean useAuth() 
		{ 
			return true; 
		}
	 
	@Test
	public void verifyMyCart()
	{
		MyCartPage cart = new MyCartPage(getPage());
		cart.navigateTo(ConfigReader.getUrl());
		cart.cartClick();
		assertThat(cart.ProductsInCart("ZARA COAT 3")).isVisible();
		String chk = cart.removeProduct("IPHONE 13 PRO");
		System.out.println("...........cart badge---------"+chk);
		assertEquals(chk,"2");
		cart.Checkout();
		assertThat(cart.paymentPageLanding()).isVisible();

	}

}
