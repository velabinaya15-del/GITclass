package org.SauceDemo;

import org.helper.BaseClass;

public class Datadriven extends BaseClass {
	
	public static void main(String[] args) {
		
		
		writeData("Excel\\detailStoring.xlsx","Sauce", 0, 0, "Username");
		writeData("Excel\\detailStoring.xlsx","Sauce", 0, 1, "Password");
		writeData("Excel\\detailStoring.xlsx","Sauce", 0, 2, "Firstname");
		writeData("Excel\\detailStoring.xlsx","Sauce", 0, 3, "Lastname");
		writeData("Excel\\detailStoring.xlsx","Sauce", 0, 4, "Postal Code");
		writeData("Excel\\detailStoring.xlsx","Sauce", 1, 0, "standard_user");
		writeData("Excel\\detailStoring.xlsx","Sauce", 1, 1, "secret_sauce");
		writeData("Excel\\detailStoring.xlsx","Sauce", 1, 2, "Abinaya");
		writeData("Excel\\detailStoring.xlsx","Sauce", 1, 3, "Velmurugan");
		writeData("Excel\\detailStoring.xlsx","Sauce", 1, 4, "606304");
	}

}
