package org.Adactin;

import org.helper.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpojo extends BaseClass{
public  Loginpojo() {
		
		PageFactory.initElements(driver, this);
}

@FindBy(id = "username")
private WebElement username;

@FindBy(id = "password")
private WebElement password;

@FindBy(id = "login")
private WebElement loginBtn;

public WebElement getLoginBtn() {
	return loginBtn;
}

public WebElement getUsername() {
    return username;
}

public WebElement getPassword() {
    return password;
}





@FindBy(id = "location")
private WebElement location;

@FindBy(id = "hotels")
private WebElement hotels;

@FindBy(id = "room_type")
private WebElement roomType;

@FindBy(id="room_nos")
private WebElement roomNos;

@FindBy(id = "datepick_in")
private WebElement checkIn;

@FindBy(id = "datepick_out")
private WebElement checkOut;

@FindBy(id = "adult_room")
private WebElement adults;

@FindBy(id = "child_room")
private WebElement children;

@FindBy(id = "Submit")
private WebElement searchBtn;

public WebElement getLocation() {
	return location;
}

public WebElement getHotels() {
	return hotels;
}

public WebElement getRoomType() {
	return roomType;
}

public WebElement getRoomNos() {
	return roomNos;
}

public WebElement getCheckIn() {
	return checkIn;
}

public WebElement getCheckOut() {
	return checkOut;
}

public WebElement getAdults() {
	return adults;
}

public WebElement getChildren() {
	return children;
}

public WebElement getSearchBtn() {
	return searchBtn;
}
@FindBy(id="radiobutton_0")
private WebElement select;

public WebElement getSelect() {
	return select;
}

@FindBy(id="continue")
private WebElement Continue;

public WebElement getContinue() {
	return Continue;
}

@FindBy(id="first_name")
private WebElement firstname;

@FindBy(id="last_name")
private WebElement lastname;

@FindBy(id="address")
private WebElement address;

@FindBy(id="cc_num")
private WebElement cardnumber;

@FindBy(id="cc_type")
private WebElement type;

@FindBy(id="cc_exp_month")
private WebElement month;

@FindBy(id="cc_exp_year")
private WebElement year;

@FindBy(id="cc_cvv")
private WebElement cvvnum;

@FindBy(id="book_now")
private WebElement booknow;

public WebElement getFirstname() {
	return firstname;
}

public WebElement getLastname() {
	return lastname;
}

public WebElement getAddress() {
	return address;
}

public WebElement getCardnumber() {
	return cardnumber;
}

public WebElement getType() {
	return type;
}

public WebElement getMonth() {
	return month;
}

public WebElement getYear() {
	return year;
}

public WebElement getCvvnum() {
	return cvvnum;
}

public WebElement getBooknow() {
	return booknow;
}
@FindBy(id="order_no")
private WebElement orderno;

public WebElement getOrderno() {
	return orderno;
}


}
