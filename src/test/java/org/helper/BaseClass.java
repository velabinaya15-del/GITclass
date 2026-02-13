package org.helper;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseClass {

	public static WebDriver driver;
	public static JavascriptExecutor js;
	public static WebDriverWait wait;
	
	public static void openChrome() {
		driver= new ChromeDriver();
		js = (JavascriptExecutor) driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	public static void openfirefox() {
		driver = new FirefoxDriver();
		js = (JavascriptExecutor) driver;
	}
	public static void maxwin() {
	driver.manage().window().maximize();
}
	public static void tasklink(String Url) {
		driver.get(Url);
	}
	
	 public static void closeBrowser() {
	        driver.quit();
	    }
	
	 public static void typeText(WebElement element, String text) {
		 element.sendKeys(text);
        }
	 public static void selectByText(WebElement element, String text) {
		    Select s = new Select(element);
		    s.selectByVisibleText(text);
		}

	
	 public static void Click(WebElement element) {
		 element.click();
	 }
	 
	public static void jsClick(List<WebElement> ref){
		js.executeScript("arguments[0].click();", ref); 
	   
	    
	}
	public static void jsClick(WebElement ref){
		js.executeScript("arguments[0].click();",ref); 
		
	}
	public static  void passthevaluejs(WebElement element, String value) {
	   
	   js.executeScript("arguments[0].value='" + value + "';", element);
	}
	public static void scrollIntoView(WebElement element) {
	    
	    js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
	    public static void switchFrame(WebElement ref) {
	    	driver.switchTo().frame(ref);
	    }
	    public static void createWait(int seconds) {
	        wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
	    }
	    public static void waitForVisibility(WebElement ref) {
	        wait.until(ExpectedConditions.visibilityOf(ref));
	    }
	        

 public static String getDataFromExcel(String expath , String shname , int rowno , int cellno) throws IOException{
	 File f = new File(expath);
	 FileInputStream fin = new FileInputStream(f);
	 Workbook wb = new XSSFWorkbook(fin);
	 
	 Sheet sh = wb.getSheet(shname);
	 Row r = sh.getRow(rowno);
	 Cell c = r.getCell(cellno);

	 String s1 ;
		    if (c.getCellType() == 1) {            // STRING
		        s1 = c.getStringCellValue();
		     
		    }
		    else if (DateUtil.isCellDateFormatted(c)) {  // DATE
		        Date date = c.getDateCellValue();
		        SimpleDateFormat sim = new SimpleDateFormat("dd-MMM-yyyy");
		        s1  = sim.format(date);
		    
		    }
		    else {                                // NUMERIC
		        double d = c.getNumericCellValue();
		        long l = (long) d;                // remove .0
		        s1 = String.valueOf(l);
		      
		    }
    return s1 ;
 }
 
 public static void writeData(String exPath, String shname, int rowNo, int cellNo, String data) {

	    try {
	        File f = new File(exPath);
	        Workbook wb = null;

	        // If file already exists → open
	        if (f.exists()) {
	            FileInputStream fin = new FileInputStream(f);
	            wb = new XSSFWorkbook(fin);
	            
	        }
	        // New file (first time) → create workbook
	        else {
	            wb = new XSSFWorkbook();
	        }

	        // Get sheet → If not exists, create
	        Sheet sh = wb.getSheet(shname);
	        if (sh == null) {
	            sh = wb.createSheet(shname);
	        }

	        // Get row → If not exists, create
	        Row row = sh.getRow(rowNo);
	        if (row == null) {
	            row = sh.createRow(rowNo);
	        }

	        // Get cell → If not exists, create
	        Cell cell = row.getCell(cellNo);
	        if (cell == null) {
	            cell = row.createCell(cellNo);
	        }

	        // Write value
	        cell.setCellValue(data);

	        // Save the file
	        FileOutputStream fout = new FileOutputStream(exPath);
	        wb.write(fout);
	        fout.close();
	       

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
 

public static int getRowCount(String path, String shname) throws IOException {
	File f = new File("Excel\\detailStoring.xlsx");
	 FileInputStream fin = new FileInputStream(f);
	 Workbook wb = new XSSFWorkbook(fin);
	 Sheet sh = wb.getSheet(shname);
	 return sh.getPhysicalNumberOfRows(); 
}
public static int getTotalCells(String path, String shname) throws IOException {
	File f = new File("Excel\\detailStoring.xlsx");
	 FileInputStream fin = new FileInputStream(f);
	 Workbook wb = new XSSFWorkbook(fin);
	 Sheet sh = wb.getSheet(shname);
	 
    int totalCells = 0;
    int totalRows = sh.getPhysicalNumberOfRows();

    for (int i = 0; i < totalRows; i++) {
        Row row = sh.getRow(i);
        if (row != null) {
            totalCells += row.getPhysicalNumberOfCells();
        }
    }
	return totalCells;
}
//public static void passthevaluejs(WebElement ele, String value) {
  //  JavascriptExecutor js = (JavascriptExecutor) driver;
   // js.executeScript(
           // "arguments[0].focus();", ele);
      //  js.executeScript(
         //   "arguments[0].value = arguments[1];", ele, value);
       // js.executeScript(
          //  "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", ele);
       // js.executeScript(
          //  "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));", ele);
   // }
}
