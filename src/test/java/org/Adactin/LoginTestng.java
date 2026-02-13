package org.Adactin;

import org.helper.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginTestng extends BaseClass{
	
public LoginTestng() {
		
		PageFactory.initElements(driver, this);
}

		
		  
		    @FindBy(id = "username")
		    private WebElement username;

		    // Password
		    @FindBy(id = "password")
		    private WebElement password;

		    // Confirm Password
		    @FindBy(id = "re_password")
		    private WebElement confirmPassword;

		    // Full Name
		    @FindBy(id = "full_name")
		    private WebElement fullName;

		    // Email
		    @FindBy(id = "email_add")
		    private WebElement email;

		    // Terms & Conditions
		    @FindBy(id = "tnc_box")
		    private WebElement terms;

		    // Register button
		    @FindBy(id = "Submit")
		    private WebElement registerBtn;

		    // Click here to login link
		    @FindBy(linkText = "Click here to login")
		    private WebElement loginLink;

		 

		    public WebElement getUsername() {
		        return username;
		    }

		    public WebElement getPassword() {
		        return password;
		    }

		    public WebElement getConfirmPassword() {
		        return confirmPassword;
		    }

		    public WebElement getFullName() {
		        return fullName;
		    }

		    public WebElement getEmail() {
		        return email;
		    }

		    public WebElement getTerms() {
		        return terms;
		    }

		    public WebElement getRegisterBtn() {
		        return registerBtn;
		    }

		    public WebElement getLoginLink() {
		        return loginLink;
		    }
		    @FindBy(id = "password_span")
		    private WebElement passwordError;

		    @FindBy(id = "re_password_span")
		    private WebElement confirmPasswordError;
		    
		    public WebElement getPasswordError() {
		        return passwordError;
		    }

		    public WebElement getConfirmPasswordError() {
		        return confirmPasswordError;
		    }
		    @FindBy(id = "password_span")
		    private WebElement passwordError1;

		    public WebElement getPasswordError1() {
		        return passwordError;
		    }
}

