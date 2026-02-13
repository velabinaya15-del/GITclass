package datadriven;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelData {

	
	public static void main(String[] args) throws IOException {
		
		File f = new File("Excel\\detailStoring.xlsx");
		
		Workbook wb = new XSSFWorkbook();
		
		Sheet sh1 = wb.createSheet("Details");
		
		Row r1= sh1.createRow(0);
		
		Cell r1c1 = r1.createCell(0);
		Cell r1c2 = r1.createCell(1);
		Cell r1c3 = r1.createCell(2);
		Cell r1c4 = r1.createCell(3);

		r1c1.setCellValue("Name");
		r1c2.setCellValue("Age");
		r1c3.setCellValue("Phone");
		r1c4.setCellValue("DOB");

		Row r2 = sh1.createRow(1);

		Cell r2c1 = r2.createCell(0);
		Cell r2c2 = r2.createCell(1);
		Cell r2c3 = r2.createCell(2);
		Cell r2c4 = r2.createCell(3);

		r2c1.setCellValue("Abinaya");
		r2c2.setCellValue("23");
		r2c3.setCellValue("9876543210");
		r2c4.setCellValue("15,Jun-2001");
		
		Row r3 = sh1.createRow(2);

		Cell r3c1 = r3.createCell(0);
		Cell r3c2 = r3.createCell(1);
		Cell r3c3 = r3.createCell(2);
		Cell r3c4 = r3.createCell(3);

		r3c1.setCellValue("Saranya");
		r3c2.setCellValue("24");
		r3c3.setCellValue("8765432109");
		r3c4.setCellValue("12,Jan-1996");
		
		Row r4 = sh1.createRow(3);
		Cell r4c1 = r4.createCell(0);
		Cell r4c2 = r4.createCell(1);
		Cell r4c3 = r4.createCell(2);
		Cell r4c4 = r4.createCell(3);

		r4c1.setCellValue("Mi");
		r4c2.setCellValue("25");
		r4c3.setCellValue("9090909090");
		r4c4.setCellValue("03,Feb-2000");
		
		Row r5 = sh1.createRow(4);
		Cell r5c1 = r5.createCell(0);
		Cell r5c2 = r5.createCell(1);
		Cell r5c3 = r5.createCell(2);
		Cell r5c4 = r5.createCell(3);

		r5c1.setCellValue("Shubha");
		r5c2.setCellValue("22");
		r5c3.setCellValue("9000088888");
		r5c4.setCellValue("11,Mar-1998");
		
		Row r6 = sh1.createRow(5);
		Cell r6c1 = r6.createCell(0);
		Cell r6c2 = r6.createCell(1);
		Cell r6c3 = r6.createCell(2);
		Cell r6c4 = r6.createCell(3);

		r6c1.setCellValue("Keerthana");
		r6c2.setCellValue("26");
		r6c3.setCellValue("8883003451");
		r6c4.setCellValue("31,Dec-1999");
         
		Row r7 = sh1.createRow(6);
		Cell r7c1 = r7.createCell(0);
		Cell r7c2 = r7.createCell(1);
		Cell r7c3 = r7.createCell(2);
		Cell r7c4 = r7.createCell(3);

		r7c1.setCellValue("Raja");
		r7c2.setCellValue("27");
		r7c3.setCellValue("9099112233");
		r7c4.setCellValue("01,Apr-1995");
		
		Row r8 = sh1.createRow(7);
		Cell r8c1 = r8.createCell(0);
		Cell r8c2 = r8.createCell(1);
		Cell r8c3 = r8.createCell(2);
		Cell r8c4 = r8.createCell(3);

		r8c1.setCellValue("Ram");
		r8c2.setCellValue("28");
		r8c3.setCellValue("8888777766");
		r8c4.setCellValue("07,Jul-2002");
		
		Row r9 = sh1.createRow(8);
		Cell r9c1 = r9.createCell(0);
		Cell r9c2 = r9.createCell(1);
		Cell r9c3 = r9.createCell(2);
		Cell r9c4 = r9.createCell(3);

		r9c1.setCellValue("Arul");
		r9c2.setCellValue("29");
		r9c3.setCellValue("9998899990");
		r9c4.setCellValue("09,Aug-1994");
		
		Row r10 = sh1.createRow(9);
		Cell r10c1 = r10.createCell(0);
		Cell r10c2 = r10.createCell(1);
		Cell r10c3 = r10.createCell(2);
		Cell r10c4 = r10.createCell(3);

		r10c1.setCellValue("Vishnu");
		r10c2.setCellValue("30");
		r10c3.setCellValue("7777666655");
		r10c4.setCellValue("15,Sep-1997");

		Row r11 = sh1.createRow(10);
		Cell r11c1 = r11.createCell(0);
		Cell r11c2 = r11.createCell(1);
		Cell r11c3 = r11.createCell(2);
		Cell r11c4 = r11.createCell(3);

		r11c1.setCellValue("Prabha");
		r11c2.setCellValue("24");
		r11c3.setCellValue("6666555544");
		r11c4.setCellValue("22,Oct-1998");
		
		Row r12= sh1.createRow(11);
		
		Cell r12c1 = r12.createCell(0);
		Cell r12c2 = r12.createCell(1);
		Cell r12c3 = r12.createCell(2);
		Cell r12c4 = r12.createCell(3);

		r11c1.setCellValue("yuva");
		r11c2.setCellValue("24");
		r11c3.setCellValue("9876543344");
		r11c4.setCellValue("22,sep-1999");
		
		FileOutputStream fo = new FileOutputStream(f);
		wb.write(fo);
		
		System.out.println("Data Added Successfully");
	}
}
