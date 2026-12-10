package com.automation.tests;

import static org.testng.Assert.assertEquals;

import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.pages.TableDynamicSolnPage;
import com.automation.pages.TablePage;
import com.automation.utils.JsonDataReader;

public class TableTest extends BaseTest{

	/*
	@Test
	public void manipulateTable()
	{
		TablePage table = new TablePage(getPage());
		table.navigateTo("https://rahulshettyacademy.com/AutomationPractice");
		
		String data = table.getAmount("Dwayne");
		assertEquals("48", data);
		System.out.println("....................."+data);
		
		int totalAmount = table.getTotalAmout();
		assertEquals(296,totalAmount);
		System.out.println("....................."+totalAmount);
	}
	
	public void manipulateTableDunamicSoln()
	{
		TableDynamicSolnPage table = new TableDynamicSolnPage(getPage());
		table.navigateTo("https://rahulshettyacademy.com/AutomationPractice");
		
		String data = table.getCellValue("Dwayne","Amount");
		assertEquals("48", data);
		System.out.println("Dynamic....................."+data);
		
		int totalAmount = table.getColumnSum("Amount");
		assertEquals(296,totalAmount);
		System.out.println("Dynamic....................."+totalAmount);
	}*/
	
	@DataProvider(name = "tableData", parallel = true)
	public Object[][] getTableData() {
	    return JsonDataReader.getJsonDataAsDataProvider("testdata/tableData.json");
	}

	@Test(dataProvider = "tableData")
	public void verifyTableCellDataDriven(HashMap<String, String> input) {
	    TableDynamicSolnPage tablePage = new TableDynamicSolnPage(getPage());
	    tablePage.navigateTo("https://rahulshettyacademy.com/AutomationPractice");
	    System.out.println(".................."+input.get("name")+".............");
	    String actual = tablePage.getCellValue(input.get("name"), input.get("column"));
	    Assert.assertEquals(actual, input.get("expectedValue"));
	}

}

