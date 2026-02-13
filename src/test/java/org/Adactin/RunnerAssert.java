package org.Adactin;

import org.helper.BaseClass;
import org.junit.Assert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class RunnerAssert extends BaseClass {

	
	@BeforeClass
	
	public void launchBrowser() {
	    openChrome();
	    maxwin();
	    driver.get("https://adactinhotelapp.com/");
	}
	
	@Test
	public void test() {
		
		Loginpojo l = new Loginpojo();
		passthevaluejs(l.getUsername(), "Vihin123");
		passthevaluejs(l.getPassword(), "Vihin123");
		l.getLoginBtn().click();
		

Assert.assertEquals(driver.getCurrentUrl(),"https://adactinhotelapp.com/Register.php" );
	}
}		
//selectByText(l.getLocation(), l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 2));
//selectByText(l.getHotels(), l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 11));	
//selectByText(l.getRoomType()," Standard");
//selectByText(l.getRoomNos(), "1 - One");
//	passthevaluejs(l.getCheckIn(), "17/12/2025");
//	passthevaluejs(l.getCheckOut(), "18/12/2025");
//	selectByText(l.getAdults(), "2 - Two");
// selectByText(l.getChildren(),"0 - None");
//	l.getSearchBtn().click();
//	l.getSelect().click();
//	l.getContinue().click();
//	
//	passthevaluejs(l.getFirstname() ,l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 13));
//	passthevaluejs(l.getLastname() ,l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 14));
//	passthevaluejs(l.getAddress(), l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 15));
//	selectByText(l.getType(), "VISA");
//	selectByText(l.getMonth(), "December");
//	selectByText(l.getYear(), "2028");
//	passthevaluejs(l.getCardnumber() ,l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 16));
//	passthevaluejs(l.getCvvnum() ,l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactin", 1, 17));
//	
//	l.getBooknow().click();
//	wait.until(ExpectedConditions.visibilityOf(l.getOrderno()));
//   String orderno = l.getOrderno().getAttribute("Value");
//		System.out.println("Orderno:" +orderno);
//	}
//	}
//}
