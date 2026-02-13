package org.location;

import java.util.List;

import org.helper.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPojo extends BaseClass{
	
public LoginPojo() {
		
		PageFactory.initElements(driver, this);
	}

@FindBy(id="name")
private WebElement fullName;

@FindBy(id="email")
private WebElement email;

@FindBy(id="password")
private WebElement password;

@FindBy(id="mobile")
private WebElement mobile;

@FindBy(xpath="//div[@data-val='exp']")
private WebElement experiencedBtn;

@FindBy(xpath="//span[@class='chk-label']")
private WebElement checkbox;


@FindBy(xpath = "//button[text()='Register now']")
private WebElement registerBtn;

public WebElement getRegisterBtn() {
	return registerBtn;
}

public WebElement getFullName() {
	return fullName;
}

public WebElement getEmail() {
	return email;
}

public WebElement getPassword() {
	return password;
}

public WebElement getMobile() {
	return mobile;
}

public WebElement getExperiencedBtn() {
	return experiencedBtn;
}




public WebElement getCheckbox() {
	return checkbox;
}

}
    

	