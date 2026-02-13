package org.Adactin;

import org.helper.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


	public class Regtestng extends BaseClass{
		
		public Regtestng() {
				
				PageFactory.initElements(driver, this);
		}

				  @FindBy(xpath ="//a[text()='New User Register Here']") 
				    private WebElement registerLink;
				   // Getter methods
				    public WebElement getRegisterLink() {
				        return registerLink;
				    }
}
