package org.dribble;

import org.helper.BaseClass;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class RunnerDribble extends BaseClass {
	
		  @Test
		    public void verifyEmailInLogin() throws InterruptedException {
	openChrome();
	maxwin();
	tasklink("https://dribbble.com/tags/travel-app-login");
	
	Logindribble l = new Logindribble();
	 waitForVisibility(l.getSignin());
    jsClick(l.getSignin());
       
       l.getEmail().sendKeys("velabinaya15@gmail.com");
       
      jsClick(l.getContinue());
       
       Assert.assertEquals("velabinaya15@gmail.com", l.getEmail().getAttribute("value"));
       
       
	
		  }
}
