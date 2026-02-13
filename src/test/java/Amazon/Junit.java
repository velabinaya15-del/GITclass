package Amazon;

import java.io.IOException;
import java.time.Duration;

import org.helper.BaseClass;
import org.junit.After;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Junit extends BaseClass{

	@BeforeClass
	public static void beforeclass() {
		openChrome();
		tasklink("https://www.amazon.in/");
	}
	@Test
	
	public void test() throws IOException, InterruptedException {
		LoginPojo l = new LoginPojo();
		
		
		
		l.getSignin().click();
		passthevaluejs(l.getEmail(),getDataFromExcel("Excel\\detailStoring.xlsx", "Amazon", 1, 0));
		jsClick(l.getContinue());
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(l.getProceed()));
		l.getProceed().click();
		jsClick(l.getProceed());
		
		
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait1.until(ExpectedConditions.visibilityOf(l.getName()));
		passthevaluejs(l.getName(), getDataFromExcel("Excel\\detailStoring.xlsx", "Amazon", 1, 1));
		passthevaluejs(l.getPassword(), getDataFromExcel("Excel\\detailStoring.xlsx", "Amazon", 1, 2));
		l.getVerifynum().click();
		System.out.println("Captcha Occured ");
		writeData("Excel\\detailStoring.xlsx", "Amazon", 0, 4 ,"Orderid");
		writeData("Excel\\detailStoring.xlsx", "Amazon", 1, 4 ,"#6754323");
		
		String orderid = l.getDataFromExcel("Excel\\detailStoring.xlsx", "Amazon", 1, 4);
		System.out.println("OrderId"+orderid);
		
	}
	@After
	public void after() {
		closeBrowser();
	}
}
