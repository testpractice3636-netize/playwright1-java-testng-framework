package com.automation.pages;

	import com.microsoft.playwright.Locator;
	import com.microsoft.playwright.Page;
	import java.util.List;

	public class TableDynamicSolnPage  extends BasePage {

	    private final Locator headers;
	    private final Locator rows;

	    public TableDynamicSolnPage(Page page) {
	        super(page);
	        this.headers = page.locator(".tableFixHead table#product thead th");
	        this.rows = page.locator(".tableFixHead table#product tbody tr");
	    }

	    // Step 1: Dynamically discover the column index by header name!
	    private int getColumnIndex(String columnName) {
	        List<String> headerTexts = headers.allTextContents();
	        for (int i = 0; i < headerTexts.size(); i++) {
	            if (headerTexts.get(i).trim().equalsIgnoreCase(columnName.trim())) {
	                return i;
	            }
	        }
	        throw new IllegalArgumentException("Column '" + columnName + "' not found in table headers: " + headerTexts);
	    }

	    // Step 2: Reusable dynamic cell lookup by Row Text + Column Header Name!
	    public String getCellValue(String rowIdentifier, String columnName) {
	        int colIndex = getColumnIndex(columnName);
	        Locator targetRow = rows.filter(new Locator.FilterOptions().setHasText(rowIdentifier));
	        return targetRow.locator("td").nth(colIndex).textContent().trim();
	    }

	    // Step 3: Dynamic column sum by Column Header Name!
	    public int getColumnSum(String columnName) {
	        int colIndex = getColumnIndex(columnName);
	        int sum = 0;
	        int rowCount = rows.count();
	        
	        for (int i = 0; i < rowCount; i++) {
	            String cellText = rows.nth(i).locator("td").nth(colIndex).textContent().trim();
	            if(isInteger(cellText)) 
	            sum += Integer.parseInt(cellText);
	            else
	    	        throw new IllegalArgumentException("Column '" + columnName + "' not an integer : ");

	        }
	        
	        return sum;
	    }
	    public boolean isInteger(String text) {
	        if (text == null || text.trim().isEmpty()) {
	            return false;
	        }
	        try {
	            Integer.parseInt(text.trim());
	            return true;
	        } catch (NumberFormatException e) {
	            return false;
	        }
	    }
	    /*
	    public String advancedGetValue()
	    {
	    	WebTable fixedTable = new WebTable(page.locator(".tableFixHead table#product"));
	    	String amount = fixedTable.getCellValue("Dwayne", "Amount");
	    }*/
	}

