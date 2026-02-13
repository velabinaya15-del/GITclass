package org.Facebook1;

import java.io.IOException;

import org.helper.BaseClass;
import org.junit.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class RunnerFace extends BaseClass{
	
	@BeforeClass
	public void launchBrowser() {
	    openChrome();
	    maxwin();
	    driver.get("https://www.facebook.com/");
	}
	
	@Test
	
	
	public void facebooklogin() throws IOException {
		
		LoginFace l = new LoginFace();
		l.getUsername().sendKeys(getDataFromExcel("Excel/detailStoring.xlsx", "Data1", 1, 6));
		l.getPassword().sendKeys(getDataFromExcel("Excel/detailStoring.xlsx", "Data1", 1, 7));
		
		Assert.assertEquals(l.getUsername().getAttribute("value"),getDataFromExcel("Excel/detailStoring.xlsx", "Data1", 1, 6));
		Assert.assertEquals( l.getPassword().getAttribute("value"),getDataFromExcel("Excel/detailStoring.xlsx", "Data1", 1, 7));
		
	}

}
