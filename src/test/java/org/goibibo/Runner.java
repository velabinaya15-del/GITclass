package org.goibibo;

import java.time.Duration;

import org.helper.BaseClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Runner extends BaseClass{
	
	@BeforeClass
	
	public static void beforeclass() {
		openChrome();
		maxwin();
		tasklink("https://www.goibibo.com/hotels/");
		
	}
    @Test

    public void test() throws InterruptedException {
	   LoginPojo l = new LoginPojo();
	
	   Thread.sleep(3000);
	   
	l.getWhere().sendKeys("Chennai");
	Thread.sleep(2000);
	l.getWhere().sendKeys(Keys.ENTER);
	
	
}
	
	
}
