package org.Adactin;

import java.io.IOException;

import org.helper.BaseClass;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DatadrivenRunner extends BaseClass{
	
	public static void main(String[] args) throws IOException, InterruptedException {
		openChrome();;
		 maxwin();
		 driver.get( "https://adactinhotelapp.com/");
		
	
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 0, "Username");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 1, "Password");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 2, "Location");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 3, "CheckInDate");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 4, "CheckOutDate");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 5, "AdultsPerRoom");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 6, "ChildrenPerRoom");
		 
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 7, "Hotels");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 8, "RoomType");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 9, "FirstName");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 10, "LastName");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 11, "BillingAddress");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 12, "CreditCardNumber");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 0, 13, "CVVNumber");

		
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 1, 0, "Abinaya123");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 1, 1, "Abinaya@123");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 1, 2, "Sydney");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 1, 3, "20/12/2025");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 1, 4, "22/12/2025");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 1, 5, "2 - Two");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 1, 6, "1 - One");
		
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 1, 7, "Hotel Sunshine");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 1, 8, "Standard");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 1, 9, "Abinaya");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 1, 10, "Velmurugan");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 1, 11, "Chennai");
		 writeData("Excel\\detailStoring.xlsx", "Adactine", 1, 12, "1234567899912324");
		 writeData("Excel\\detailStoring.xlsx","Adactine", 1, 13, "256");
		
		
		Loginpojo l = new Loginpojo();
		typeText(l.getUsername(),"RamkumarAbi156" );
		typeText(l.getPassword(),"@Abi123"  );
		
		l.getLoginBtn().click();
		
	
	
		
selectByText(l.getLocation(), l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactine", 1, 2));
selectByText(l.getHotels(), "Hotel Sunshine");	
selectByText(l.getRoomType()," Standard");
selectByText(l.getRoomNos(), "1 - One");
	passthevaluejs(l.getCheckIn(), "17/12/2025");
	passthevaluejs(l.getCheckOut(), "18/12/2025");
	selectByText(l.getAdults(), "2 - Two");
 selectByText(l.getChildren(),"0 - None");
	l.getSearchBtn().click();
	l.getSelect().click();
	l.getContinue().click();
	
	passthevaluejs(l.getFirstname() ,l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactine", 1, 9));
	passthevaluejs(l.getLastname() ,l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactine", 1, 10));
	passthevaluejs(l.getAddress(), l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactine", 1, 11));
	selectByText(l.getType(), "VISA");
	selectByText(l.getMonth(), "December");
	selectByText(l.getYear(), "2028");
	passthevaluejs(l.getCardnumber() ,l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactine", 1, 12));
	passthevaluejs(l.getCvvnum() ,l.getDataFromExcel("Excel\\detailStoring.xlsx", "Adactine", 1, 13));
	
	l.getBooknow().click();
	
	System.out.println("Running Sucessfully");
	}


	
}
