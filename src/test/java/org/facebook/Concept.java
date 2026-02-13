package org.facebook;

import org.helper.BaseClass;
import org.jspecify.annotations.Nullable;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class Concept extends BaseClass{
	
	@BeforeClass
    public static void beforeClass() {
		openChrome();
		System.out.println("Browser launched");
}
	
	  @Before
	  
	 public void before() {
		  tasklink("https://www.facebook.com/");
	  }
	  @Test
	  public void Testtitle() {
		  @Nullable
	      String title = driver.getTitle();
		  Assert.assertTrue(title.contains("Facebook"));
		  
	  }
	  
	  @After
	  
	  public void after() {
		  System.out.println("testcase completed");
		  
	  }
	  
	  @AfterClass
	  
	  public static void afterclass() {
		  closeBrowser();
		  System.out.println("Browser closed");
		  
	  }
	  
}
