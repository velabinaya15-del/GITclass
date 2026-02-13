package org.shopify;

import org.helper.BaseClass;
import org.junit.BeforeClass;
import org.junit.Test;

import junit.framework.Assert;

public class RunnerShopify extends BaseClass{
	
@BeforeClass
	
	public static void beforeclass() {
		openChrome();
		maxwin();
		tasklink("https://www.shopify.com/in/logout?dest=default");
}
@Test
public void test() throws InterruptedException {
	Loginshopify l = new Loginshopify();
	
	l.getLoginBtn().click();
	
	
	Thread.sleep(50);
	l.getEmail().sendKeys("velabinaya15@gmail.com");
	
	jsClick(l.getContinue());
	

    Assert.assertEquals("velabinaya15@gmail.com", l.getEmail().getAttribute("value"));
    System.out.println("Input Data is Correct");
 
}
}
