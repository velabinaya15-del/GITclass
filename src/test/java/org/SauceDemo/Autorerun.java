package org.SauceDemo;
import java.io.IOException;
import java.time.Duration;

import org.helper.BaseClass;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class Autorerun  extends BaseClass {
	
	@Test
	public void verifyTitle() {
	    openChrome();
	    maxwin();
	    driver.get("https://www.saucedemo.com/");
	    Assert.assertEquals(driver.getTitle(), "Swag Labs");
	    driver.quit();
	    
	}
	@Test
	public void Functionalitycheck() throws IOException {
	    openChrome();
	    maxwin();
	    driver.get("https://www.saucedemo.com/");
	    Loginsauce l = new Loginsauce();
	    l.getUsername().sendKeys(getDataFromExcel("Excel\\detailStoring.xlsx","Sauce", 1, 0));
	    l.getPassword().sendKeys(getDataFromExcel("Excel\\detailStoring.xlsx","Sauce", 1, 1));
	    l.getLoginBtn().click();

	    Assert.assertEquals(driver.getCurrentUrl(), "https://flipkart.html");
	    
	}
	
	@AfterMethod
	public void tearDown1() {
	    if (driver != null) {
	        driver.quit();
	    }
	}

	
	
	@Test
	public void addProductToCart() throws InterruptedException, IOException {
	  openChrome();
    maxwin();
    driver.get("https://www.saucedemo.com/");
    Loginsauce l = new Loginsauce();
    l.getUsername().sendKeys(getDataFromExcel("Excel\\detailStoring.xlsx","Sauce", 1, 0));
    l.getPassword().sendKeys(getDataFromExcel("Excel\\detailStoring.xlsx","Sauce", 1, 1));
    l.getLoginBtn().click();
 // Wait for page and notification to disappear
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    wait.until(ExpectedConditions.visibilityOf(l.getPageTitle()));
    wait.until(ExpectedConditions.elementToBeClickable(l.getAddToCart()));
    Assert.assertEquals(l.getPageTitle().getText(), "Products");
    
    l.getAddToCart().click();
    wait.until(ExpectedConditions.textToBePresentInElement(l.getCartBadge(), "1"));
    l.getCart().click();
    
    Assert.assertEquals(l.getCartBadge().getText(), "2");

}  
	@AfterMethod
	public void tearDown() {
	    if (driver != null) {
	        driver.quit();
	    }
	}
	
	@Test
	public void checkoutProduct() throws InterruptedException, IOException {
	  openChrome();
    maxwin();
    driver.get("https://www.saucedemo.com/");
    Loginsauce l = new Loginsauce();
     l.getUsername().sendKeys(getDataFromExcel("Excel\\detailStoring.xlsx","Sauce", 1, 0));
	    l.getPassword().sendKeys(getDataFromExcel("Excel\\detailStoring.xlsx","Sauce", 1, 1));
    l.getLoginBtn().click();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
  
    wait.until(ExpectedConditions.elementToBeClickable(l.getAddToCart()));
    l.getAddToCart().click();
    
    l.getCart().click();
    wait.until(ExpectedConditions.elementToBeClickable(l.getCheckoutBtn()));
    
    Thread.sleep(5000);
   
   l.getCheckoutBtn().click();
 
   
  l.getFirstName().sendKeys(getDataFromExcel("Excel\\detailStoring.xlsx","Sauce", 1, 2));
l.getLastName().sendKeys(getDataFromExcel("Excel\\detailStoring.xlsx","Sauce", 1, 3));
		
l.getPostalCode().sendKeys(getDataFromExcel("Excel\\detailStoring.xlsx","Sauce", 1, 4));
wait.until(ExpectedConditions.elementToBeClickable(l.getContinueBtn()));
l.getContinueBtn().click();
l.getFinishBtn().click();
wait.until(ExpectedConditions.visibilityOf(l.getOrderCompleteMsg()));
Assert.assertEquals(l.getOrderCompleteMsg().getText(), "Thank you for your order!");
   driver.quit();
	}
}






