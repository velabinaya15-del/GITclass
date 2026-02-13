package org.SauceDemo;

import org.helper.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginsauce extends BaseClass{
	
public  Loginsauce()  {
		
		PageFactory.initElements(driver, this);
}
// ===== BUILD 1 – LOGIN PAGE =====
@FindBy(id = "user-name")
private WebElement username;

@FindBy(id = "password")
private WebElement password;

@FindBy(id = "login-button")
private WebElement loginBtn;

// ===== BUILD 2 – PRODUCTS PAGE =====

@FindBy(className = "title")
private WebElement pageTitle;

public WebElement getPageTitle() {
	return pageTitle;
}
@FindBy(id = "add-to-cart-sauce-labs-backpack")
private WebElement addToCart;

@FindBy(className = "shopping_cart_link")
private WebElement cart;

@FindBy(className = "shopping_cart_badge")
private WebElement cartBadge;

public WebElement getCartBadge() {
	return cartBadge;
}
// ===== BUILD 3 – CART PAGE =====
@FindBy(id = "checkout")
private WebElement checkoutBtn;

public WebElement getUsername() {
	return username;
}

public WebElement getPassword() {
	return password;
}

public WebElement getLoginBtn() {
	return loginBtn;
}

public WebElement getAddToCart() {
	return addToCart;
}

public WebElement getCart() {
	return cart;
}

public WebElement getCheckoutBtn() {
	return checkoutBtn;
}
@FindBy(id = "first-name")
private WebElement firstName;

@FindBy(id = "last-name")
private WebElement lastName;

public WebElement getLastName() {
	return lastName;
}
@FindBy(id = "postal-code")
private WebElement postalCode;

public WebElement getPostalCode() {
	return postalCode;
}
@FindBy(id = "continue")
private WebElement continueBtn;

@FindBy(id = "finish")
private WebElement finishBtn;

@FindBy(className = "complete-header")
private WebElement orderCompleteMsg;

public WebElement getFirstName() {
	return firstName;
}

public WebElement getContinueBtn() {
	return continueBtn;
}

public WebElement getFinishBtn() {
	return finishBtn;
}

public WebElement getOrderCompleteMsg() {
	return orderCompleteMsg;
}



}
