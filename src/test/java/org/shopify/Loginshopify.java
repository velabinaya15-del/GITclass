package org.shopify;

import java.util.List;

import org.helper.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginshopify extends BaseClass{
public  Loginshopify() {
		
		PageFactory.initElements(driver, this);
}


@FindBy(xpath = "//span[text()='Log back in']")
private WebElement loginBtn;

@FindBy(xpath ="//span[text()='Log in']")
private WebElement login;

@FindBy(id="account_email")
private WebElement email;

@FindBy(xpath="//span[text()='Continue with email']")
private WebElement Continue;




public WebElement getLogin() {
	return login;
}

public WebElement getEmail() {
	return email;
}

public WebElement getLoginBtn() {
	return loginBtn;
}

public WebElement getContinue() {
	return Continue;
}
}
