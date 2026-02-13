package org.stepdefine;

import java.io.IOException;

import org.SauceDemo.Loginsauce;
import org.helper.BaseClass;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import junit.framework.Assert;

public class StepDefinition extends BaseClass {

@Given("User is on the login page")
public void user_is_on_the_login_page() {
	openChrome();
    maxwin();
    driver.get("https://www.saucedemo.com/");
    
}

@When("User enters valid username and password")
public void user_enters_valid_username_and_password() throws IOException {
	  Loginsauce l = new Loginsauce();
	 l.getUsername().sendKeys(getDataFromExcel("Excel\\detailStoring.xlsx","Sauce", 1, 0));
	    l.getPassword().sendKeys(getDataFromExcel("Excel\\detailStoring.xlsx","Sauce", 1, 1));
	    
    
}

@When("User clicks on login button")
public void user_clicks_on_login_button() {
	 Loginsauce l = new Loginsauce();
	 l.getLoginBtn().click();
   
}

@Then("User should be logged in successfully")
public void user_should_be_logged_in_successfully() {
	Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    driver.quit();
    
}


}
