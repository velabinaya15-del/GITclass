package org.Adactin;

import static org.junit.Assert.assertTrue;

import java.io.IOException;

import org.helper.BaseClass;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RunnerTestng extends BaseClass {
	

	@BeforeClass
	public void launchBrowser() {
	    openChrome();
	    maxwin();
	    driver.get("https://adactinhotelapp.com/");
	}

	
//    @Test
//    public void tc1_validRegister_assertLoginPage() throws IOException, InterruptedException {
//    	Regtestng r = new Regtestng();
//    	r.getRegisterLink().click();
//writeData("Excel/detailStoring.xlsx", "NewRegister", 1, 0, "Abinayavel2");
//writeData("Excel/detailStoring.xlsx", "NewRegister", 1, 4, "abinaya05@gmail.com");
//    	LoginTestng l = new LoginTestng();
//    	
//    	passthevaluejs(l.getUsername(),getDataFromExcel("Excel/detailStoring.xlsx", "NewRegister", 1, 0));
//    	passthevaluejs(l.getPassword(),getDataFromExcel("Excel/detailStoring.xlsx", "NewRegister", 1, 1));
//    	passthevaluejs(l.getConfirmPassword(),getDataFromExcel("Excel/detailStoring.xlsx", "NewRegister", 1, 2));
//    	passthevaluejs(l.getFullName(),getDataFromExcel("Excel/detailStoring.xlsx", "NewRegister", 1, 3));
//    	passthevaluejs(l.getEmail(),getDataFromExcel("Excel/detailStoring.xlsx", "NewRegister", 1, 4));
//    	l.getTerms().click();
//    	System.out.println("Enter Captcha manually in browser...");
//    	Thread.sleep(30000);
//    	l.getRegisterBtn().click();
//    	l.getLoginLink().click();
//    	
//    	 Assert.assertEquals(driver.getCurrentUrl(),"https://adactinhotelapp.com/index.php");
//}
//}
	
	
	
	
//	  @Test
//    public void tc2_passwordvalidation() throws IOException, InterruptedException {
//    	Regtestng r = new Regtestng();
//    	r.getRegisterLink().click();
//writeData("Excel/detailStoring.xlsx", "NewRegister", 1, 0, "Abinayavel2");
//writeData("Excel/detailStoring.xlsx", "NewRegister", 1, 4, "abinaya05@gmail.com");
//    	LoginTestng l = new LoginTestng();
//    	
//passthevaluejs(l.getUsername(),getDataFromExcel("Excel/detailStoring.xlsx", "NewRegister", 1, 0));
//    
//    	passthevaluejs(l.getFullName(),getDataFromExcel("Excel/detailStoring.xlsx", "NewRegister", 1, 3));
//    	passthevaluejs(l.getEmail(),getDataFromExcel("Excel/detailStoring.xlsx", "NewRegister", 1, 4));
//    	l.getTerms().click();
//    	System.out.println("Enter Captcha manually in browser...");
//    	Thread.sleep(30000);
//    	l.getRegisterBtn().click();
//    	
//  String passworderror = l.getPasswordError().getText();
//    Assert.assertTrue(passworderror.contains("Password is Empty"));
//   
//    String Confirmpasserror = l.getConfirmPasswordError().getText();
//    Assert.assertTrue(Confirmpasserror.contains("Confirm Password is Empty"));
//    
//  
	@Test
    
	 public void tc3() throws IOException, InterruptedException {
	    	Regtestng r = new Regtestng();
	    	r.getRegisterLink().click();
	    	writeData("Excel/detailStoring.xlsx", "NewRegister", 1, 1, "Abina");
	    	writeData("Excel/detailStoring.xlsx", "NewRegister", 1, 2, "Abina");
	    	LoginTestng l = new LoginTestng();
	    	
	    	passthevaluejs(l.getUsername(),getDataFromExcel("Excel/detailStoring.xlsx", "NewRegister", 1, 0));
	    	passthevaluejs(l.getPassword(),getDataFromExcel("Excel/detailStoring.xlsx", "NewRegister", 1, 1));
	    	passthevaluejs(l.getConfirmPassword(),getDataFromExcel("Excel/detailStoring.xlsx", "NewRegister", 1, 2));
	    	passthevaluejs(l.getFullName(),getDataFromExcel("Excel/detailStoring.xlsx", "NewRegister", 1, 3));
	    	passthevaluejs(l.getEmail(),getDataFromExcel("Excel/detailStoring.xlsx", "NewRegister", 1, 4));
	    	l.getTerms().click();
	    	System.out.println("Enter Captcha manually in browser...");
	    	Thread.sleep(30000);
	    	l.getRegisterBtn().click();
	  
	    	String passwrd = l.getPasswordError1().getText();
	    	Assert.assertTrue(passwrd.contains("Password must contain minimum 6 characters"));
	    	System.out.println(passwrd);
	}
}