package org.location;

import java.util.List;

import org.helper.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PojoClass extends BaseClass{

	public PojoClass() {
		
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[text()='Book Now']")
	private WebElement booking ;

	public WebElement getBooking() {
		return booking;
	}
	
	@FindBy(xpath="//div[@id='wis2-checkin']")
	private WebElement checkin ;

	public WebElement getCheckin() {
		return checkin;
	}
	
	@FindBy(id="wis2-checkout")
	private WebElement checkout ;

	public WebElement getCheckout() {
		return checkout;
	}
	public WebElement selectDate(String date) {
        return driver.findElement(By.xpath("//div[@data-date='" + date + "']"));
    }
	@FindBy(id="wis2-open-booking")
	private WebElement checkavailibility ;

	public WebElement getCheckavailibility() {
		return checkavailibility;
	}
	
	
	@FindBy(xpath="(//span[text()=' Select Offer '])[1]")
	private  WebElement Offer;

	public WebElement getOffer() {
	    return Offer;
	}

	
	
	}
	

