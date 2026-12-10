package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class TablePage extends BasePage{

	private final Locator rows;
	
	public TablePage(Page page)
	{
		super(page);
		this.rows = page.locator(".tableFixHead table#product tbody tr");
	}
	
	public String getAmount(String name)
	{
		Locator dataRow = rows.filter(new Locator.FilterOptions().setHasText(name));
		return dataRow.locator("td").nth(3).textContent().trim();
	}
	
	public int getTotalAmout()
	{
		  int sum = 0;
	      int rowCount = rows.count();

	        for (int i = 0; i < rowCount; i++) {
	            String amountText = rows.nth(i).locator("td").nth(3).textContent().trim();
	            
	            sum =sum + Integer.parseInt(amountText);
	        }
	        return sum; 
	}
}
