package org.goibibo;

import java.util.List;

import org.helper.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPojo extends BaseClass {
	
public  LoginPojo() {
		
		PageFactory.initElements(driver, this);
}

@FindBy(xpath = "//span[@class='logSprite icClose']")
private WebElement closePopup;

public WebElement getClosePopup() {
	return closePopup;
}

@FindBy(xpath="//span[text()='Hotels']")
private WebElement loginhotel;
  public WebElement getLoginhotel() {
	return loginhotel;
}
  @FindBy(xpath="//span[text()='Where to']")
  private WebElement where;
//  @FindBy(id = "downshift-1-input")
//private WebElement area;

    @FindBy(xpath="//a[text()='SEARCH']")
    private WebElement search;
    
    @FindBy(id="htl_id_seo_202108172041439410")
    private WebElement hotel;
    
    
   @FindBy(xpath="//button[@data-testid='selectRoomBtn']")
    private List<WebElement> selectRoom;

//	public WebElement getArea() {
//	return area;
//}

   public WebElement getSearch() {
	return search;
   }

   public WebElement getHotel() {
	return hotel;
   }

   public WebElement getWhere() {
	return where;
}

   public List<WebElement> getSelectRoom() {
	return selectRoom;
   }

   public WebElement getFirstname() {
	return firstname;
   }

   public WebElement getLastname() {
	return lastname;
   }

   public WebElement getEmail() {
	return Email;
   }

   public WebElement getPhonenumber() {
	return phonenumber;
   }

   public WebElement getPincode() {
	return pincode;
   }

   public WebElement getCheckbox() {
	return checkbox;
   }

   public List<WebElement> getSecuretrip() {
	return securetrip;
   }

   public WebElement getPayment() {
	return payment;
   }

	@FindBy(xpath="//span[text()='First Name']")
   private WebElement firstname;
   
   @FindBy(xpath="//span[text()='Last Name']")
   private WebElement  lastname;
   
   @FindBy(xpath="//span[text()='Email Address']")
   private WebElement Email;
   
   @FindBy(xpath="//input[@placeholder='Enter Phone Number']")
   private WebElement phonenumber;
   
   @FindBy(xpath="//label[text()='Enter Pincode']")
   private WebElement pincode;
   
   @FindBy(xpath="//label[text()='Confirm and save billing details to your profile']")
   private WebElement checkbox;
   
   @FindBy(xpath="//label[@class='RadioButton-module_label__E0Alk']")
   private  List<WebElement> securetrip;
   
   @FindBy(xpath="//span[text()='Proceed To Payment Options']")
   private WebElement payment;
   
}

    
   
    
  