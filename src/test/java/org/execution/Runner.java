package org.execution;


import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.util.SystemOutLogger;
import org.helper.BaseClass;
import org.location.LoginPojo;
import org.location.PojoClass;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import datadriven.ExcelData;

public class Runner extends BaseClass {

	public static void main(String[] args) throws IOException {
		
		  BaseClass b = new BaseClass();
		  
		  openChrome();
		  maxwin();
		  driver.get("https://my.naukri.com/account/register/basicdetails");
		  
		LoginPojo l = new LoginPojo();
		
		
		
		  
		 writeData("Excel\\detailStoring.xlsx","Naukri", 0, 0, "FullName");
		 writeData("Excel\\detailStoring.xlsx","Naukri", 0, 1, "Email");
		 writeData("Excel\\detailStoring.xlsx","Naukri", 0, 2, "Password");
		 writeData("Excel\\detailStoring.xlsx","Naukri", 0, 3, "Mobile");
		 writeData("Excel\\detailStoring.xlsx","Naukri", 0, 4, "WorkStatus");
		 
		 
		 
		 writeData("Excel\\detailStoring.xlsx","Naukri", 1, 0, "Abinaya");
		 writeData("Excel\\detailStoring.xlsx","Naukri", 1, 1, "Velmurugan@gmail.com");
		 writeData("Excel\\detailStoring.xlsx","Naukri", 1, 2, "Test@123");
		 writeData("Excel\\detailStoring.xlsx","Naukri", 1, 3, "6379290717");
		 writeData("Excel\\detailStoring.xlsx","Naukri", 1, 4, "Experienced");

			
		 
	passthevaluejs(l.getFullName(), getDataFromExcel("Excel\\detailStoring.xlsx","Naukri", 1, 0));
	passthevaluejs(l.getEmail(), getDataFromExcel("Excel\\detailStoring.xlsx","Naukri", 1, 1));
	passthevaluejs(l.getPassword(), getDataFromExcel("Excel\\detailStoring.xlsx","Naukri", 1, 2));
	passthevaluejs(l.getMobile(),getDataFromExcel("Excel\\detailStoring.xlsx","Naukri", 1, 3));
	
	l.getExperiencedBtn().click();

l.getCheckbox().click();
l.getRegisterBtn().click();
	System.out.println("Running succesfully");	 
		
	
		
		
		  
		
}
}
