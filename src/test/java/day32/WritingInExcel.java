package day32;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingInExcel {

	public static void main(String[] args) throws IOException {
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\TestData\\myfile.xlsx");
		
		// create a workbook
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		// create a sheet
		XSSFSheet sheet = workbook.createSheet();
		/* create data without loop
		
		XSSFRow row1 = sheet.createRow(0);
		
		row1.createCell(0).setCellValue("Selenium");
		row1.createCell(1).setCellValue("Automation");
		row1.createCell(2).setCellValue("Welcome");
		
		XSSFRow row2 = sheet.createRow(1);
		
		row2.createCell(0).setCellValue("numbers");
		row2.createCell(1).setCellValue("whole numbers");
		row2.createCell(2).setCellValue("prime numbers");*/
		
		/* creating a data using loop
		
		for(int r=0;r<=5;r++)
		{
			XSSFRow currentcell= sheet.createRow(r);
			for(int c=0;c<3;c++)
			{
				currentcell.createCell(c).setCellValue("Automation");
			}
		}*/
		
		//creating  a data on command line
		Scanner sc = new Scanner(System.in);
		for(int r=0;r<=5;r++)
		{
			XSSFRow currentcell = sheet.createRow(r);
			for(int c=0;c<3;c++)
			{
				System.out.println("Enter the data");
				String value = sc.next();
				currentcell.createCell(c).setCellValue(value);
			}
		}
		
		//attach a data to file
		
		workbook.write(file);
		workbook.close();
		file.close();
		System.out.println("writing is done.......!");
		
		

	}

}
