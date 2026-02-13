package org.dribble;

import org.helper.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Logindribble extends BaseClass {

public  Logindribble() {
		
		PageFactory.initElements(driver, this);
}
	@FindBy(xpath="//a[normalize-space()='Log in']")
	private WebElement signin;
	
	@FindBy(name="login")
	private WebElement email;
	
	@FindBy(xpath="//button[normalize-space()='Continue']")
	private WebElement Continue;

	public WebElement getSignin() {
		return signin;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getContinue() {
		return Continue;
	}
	
}
