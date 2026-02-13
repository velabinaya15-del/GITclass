package Amazon;

import org.helper.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPojo extends BaseClass{

public LoginPojo() {
		
		PageFactory.initElements(driver, this);
}

    @FindBy(xpath="//span[text()='Hello, sign in']")

    private WebElement signin;
    
    
   
    
    @FindBy(id="ap_email_login")
    private WebElement email;
    
    @FindBy(id="continue-announce")
    private WebElement Continue;
    
    
   @FindBy(xpath="//input[@class='a-button-input']")
    private WebElement proceed;

	@FindBy(id="ap_phone_number")
   private WebElement mobile;
   
   @FindBy(id="ap_customer_name")
   private WebElement name;
   
   @FindBy(id="ap_password")
   private WebElement password;
   
   @FindBy(id="continue")
   private WebElement verifynum;
   
   @FindBy(id="auth-deactivate-confirm-checkbox")
   private WebElement chekbox;
   
   @FindBy(id="auth-create-account-btn")
   private WebElement create;
   
   public WebElement getSignin() {
		return signin;
	}
   public WebElement getEmail() {
		return email;
	}

	public WebElement getContinue() {
		return Continue;
	}

	public WebElement getProceed() {
		return proceed;
	}

	public WebElement getMobile() {
		return mobile;
	}

	public WebElement getName() {
		return name;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getVerifynum() {
		return verifynum;
	}

	public WebElement getChekbox() {
		return chekbox;
	}

	public WebElement getCreate() {
		return create;
	}

	public WebElement getNewaccount() {
		return newaccount;
	}

	@FindBy(id="cvf-submit-otp-button-announce")
   private WebElement newaccount;
   
}


    
 
	
	
	

	