package com.automation.rsa.tests;

import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.rsa.pages.RSALoginPage;
import com.microsoft.playwright.Locator;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.util.HashMap;
import java.util.Map;
public class RSALoginTest extends BaseTest{

	@Test
	public void verifyRegisterAccount()
	{
		RSALoginPage rsaLogin = new RSALoginPage(getPage());
		getPage().navigate("https://rahulshettyacademy.com/client/#/auth/login");
		
		rsaLogin.registerLink();
		
		assertThat(rsaLogin.registerAccount_page()).isVisible();
		String uniqueEmail = "dwayne_" + System.currentTimeMillis() + "@test.com";
		// 1. Create the Map and put your test data inside
		Map<String, String> userDetails = new HashMap<>();
		userDetails.put("FirstName", "Testdec");
		userDetails.put("LastName", "Testdec");
		userDetails.put("Email", "Testdec@Testdec.com");
		userDetails.put("Phone", "3636363636");
		userDetails.put("Occupation", "Engineer");
		userDetails.put("Gender", "Female");
		userDetails.put("Password","Testdec@Testdec.com1");
		userDetails.put("Confirm Password","Testdec@Testdec.com1");

		// 2. Pass the Map into your POM method
		rsaLogin.registerAccount_FillPersonalDetails(userDetails);
		rsaLogin.registerAccount_SelectOccupationAndGender(userDetails);
		assertThat(rsaLogin.registerAccount_SetPasswordsAndAcceptTerms(userDetails)).isChecked();
		
		assertThat(rsaLogin.registerAccount_Submit()).containsText("Account Created Successfully");
	}
	
	public void verifyRegisterWithDuplicateEmail() {
	    RSALoginPage rsaLogin = new RSALoginPage(getPage());
	    getPage().navigate("https://rahulshettyacademy.com/client/#/auth/login");

	    rsaLogin.registerLink();

	    // Reuse valid data, but use an email that already exists in the system
	    Map<String, String> userDetails = new HashMap<>();
	    userDetails.put("FirstName", "Dwayne1");
	    userDetails.put("LastName", "Johnson1");
	    userDetails.put("Email", "dwayne@test.com"); // Existing email
	    userDetails.put("Phone", "9876543231");
	    userDetails.put("Occupation", "Engineer");
	    userDetails.put("Gender", "Female");
	    userDetails.put("Password", "Dwayne@12345");
	    userDetails.put("Confirm Password", "Dwayne@12345");

	    // Reuse all existing POM steps
	    rsaLogin.registerAccount_FillPersonalDetails(userDetails);
	    rsaLogin.registerAccount_SelectOccupationAndGender(userDetails);
	    rsaLogin.registerAccount_SetPasswordsAndAcceptTerms(userDetails);
	    rsaLogin.registerAccount_Submit();

	    // Assert the red toast error appears (Note: Rahul Shetty's site spells it "exisits")
	    assertThat(rsaLogin.getToastMessage()).containsText("User already exisits");
	}
	
	public void verifyRegisterWithWeakPassword() {
	    RSALoginPage rsaLogin = new RSALoginPage(getPage());
	    getPage().navigate("https://rahulshettyacademy.com/client/#/auth/login");

	    rsaLogin.registerLink();
		String uniqueEmail = "dwayne_" + System.currentTimeMillis() + "@test.com";

	    // Reuse valid data, but use an email that already exists in the system
	    Map<String, String> userDetails = new HashMap<>();
	    userDetails.put("FirstName", "Dwayne1");
	    userDetails.put("LastName", "Johnson1");
	    userDetails.put("Email", uniqueEmail);
	    userDetails.put("Phone", "9876543231");
	    userDetails.put("Occupation", "Engineer");
	    userDetails.put("Gender", "Female");
	    userDetails.put("Password", "dwayne12345");
	    userDetails.put("Confirm Password", "dwayne12345");

	    // Reuse all existing POM steps
	    rsaLogin.registerAccount_FillPersonalDetails(userDetails);
	    rsaLogin.registerAccount_SelectOccupationAndGender(userDetails);
	    rsaLogin.registerAccount_SetPasswordsAndAcceptTerms(userDetails);
	    rsaLogin.registerAccount_Submit();

	    // Assert the red toast error appears (Note: Rahul Shetty's site spells it "exisits")
	    assertThat(rsaLogin.getToastMessage()).containsText("Please enter 1 Special Character");
	}
	
	public void verifyRegisterWithAllEmptyFields() {
	    RSALoginPage rsaLogin = new RSALoginPage(getPage());
	    getPage().navigate("https://rahulshettyacademy.com/client/#/auth/login");

	    rsaLogin.registerLink();
		String uniqueEmail = "dwayne_" + System.currentTimeMillis() + "@test.com";

	    // Reuse valid data, but use an email that already exists in the system
	    Map<String, String> userDetails = new HashMap<>();
	    userDetails.put("FirstName", "");
	    userDetails.put("LastName", "");
	    userDetails.put("Email","" );
	    userDetails.put("Phone", "9887988778");
	    userDetails.put("Occupation", "Engineer");
	    userDetails.put("Gender", "Female");
	    userDetails.put("Password", "");
	    userDetails.put("Confirm Password", "");

	    // Reuse all existing POM steps
	    rsaLogin.registerAccount_FillPersonalDetails(userDetails);
	    rsaLogin.registerAccount_SelectOccupationAndGender(userDetails);
	    rsaLogin.registerAccount_SetPasswordsAndAcceptTerms(userDetails);
	    rsaLogin.registerAccount_Submit();

	    assertThat(rsaLogin.getValidationMsg("*First Name is required")).isVisible();
	    assertThat(rsaLogin.getValidationMsg("*Email is required")).isVisible();
	    //assertThat(rsaLogin.getValidationMsg("*Phone Number is required")).isVisible();
	    assertThat(rsaLogin.getValidationMsg("*Password is required")).isVisible();
	    assertThat(rsaLogin.getValidationMsg("Confirm Password is required")).isVisible();
	    //assertThat(rsaLogin.getValidationMsg("*Please check above checkbox")).isVisible();
	    //assertThat(rsaLogin.getErrorForField("First Name")).hasText("*First Name is required");
	}

	
	
	public void verifyRegisterWithAllEmptyField() {
	    RSALoginPage rsaLogin = new RSALoginPage(getPage());
	    getPage().navigate("https://rahulshettyacademy.com/client/#/auth/login");

	    rsaLogin.registerLink();
		String uniqueEmail = "dwayne_" + System.currentTimeMillis() + "@test.com";

	    // Reuse valid data, but use an email that already exists in the system
	    Map<String, String> userDetails = new HashMap<>();
	    userDetails.put("FirstName", "");
	    userDetails.put("LastName", "");
	    userDetails.put("Email","" );
	    userDetails.put("Phone", "9887988778");
	    userDetails.put("Occupation", "Engineer");
	    userDetails.put("Gender", "Female");
	    userDetails.put("Password", "");
	    userDetails.put("Confirm Password", "");

	    // Reuse all existing POM steps
	    rsaLogin.registerAccount_FillPersonalDetails(userDetails);
	    rsaLogin.registerAccount_SelectOccupationAndGender(userDetails);
	    rsaLogin.registerAccount_SetPasswordsAndAcceptTerms(userDetails);
	    rsaLogin.registerAccount_Submit();
	    
	    
	    assertThat(rsaLogin.getErrorForField("First Name")).hasText("*First Name is required");
	    assertThat(rsaLogin.getErrorForField("email@example.com")).hasText("*Email is required");
	    System.out.println("0000000000---ALL DONE----00000");
	}
}
