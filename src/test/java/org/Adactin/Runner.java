package org.Adactin;

import java.io.IOException;
import java.time.Duration;

import org.helper.BaseClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Runner extends BaseClass{
	
	@BeforeClass
	
	public static void beforeclass(){
       openChrome();
       tasklink("https://adactinhotelapp.com/SearchHotel.php");
	
	}
	
	@Test

public void test() throws IOException {
		
		Loginpojo l = new Loginpojo();
		passthevaluejs(l.getUsername(), "RamkumarAbi156");
		passthevaluejs(l.getPassword(), "@Abi123");
		l.getLoginBtn().click();
		
	
	
		
selectByText(l.getLocation(), l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 2));
selectByText(l.getHotels(), l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 11));	
selectByText(l.getRoomType()," Standard");
selectByText(l.getRoomNos(), "1 - One");
	passthevaluejs(l.getCheckIn(), "17/12/2025");
	passthevaluejs(l.getCheckOut(), "18/12/2025");
	selectByText(l.getAdults(), "2 - Two");
 selectByText(l.getChildren(),"0 - None");
	l.getSearchBtn().click();
	l.getSelect().click();
	l.getContinue().click();
	
	passthevaluejs(l.getFirstname() ,l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 13));
	passthevaluejs(l.getLastname() ,l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 14));
	passthevaluejs(l.getAddress(), l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 15));
	selectByText(l.getType(), "VISA");
	selectByText(l.getMonth(), "December");
	selectByText(l.getYear(), "2028");
	passthevaluejs(l.getCardnumber() ,l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 16));
	passthevaluejs(l.getCvvnum() ,l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 17));
	
	l.getBooknow().click();
	wait.until(ExpectedConditions.visibilityOf(l.getOrderno()));
   String orderno = l.getOrderno().getAttribute("Value");
		System.out.println("Orderno:" +orderno);
	}
	}
	
	

