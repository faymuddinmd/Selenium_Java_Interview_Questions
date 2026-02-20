package day32;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcel {

	//Excel file-> workbook->sheets->rows->cells
	public static void main(String[] args) throws IOException {
		FileInputStream file = new FileInputStream("C:\\Users\\Mohammad\\RestAssure\\WebDriverPractice\\TestData\\data.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		
		int totalrows = sheet.getLastRowNum();
		
		int totalcells= sheet.getRow(1).getLastCellNum();
		
		System.out.println("no of rows: "+totalrows+"\nno of columns: "+totalcells);// rows =4 & columns =4
		
		for(int r=0;r<=totalrows;r++)
		{
			XSSFRow currentRow= sheet.getRow(r);
			for(int c=0;c<totalcells;c++)
			{
				String value = currentRow.getCell(c).toString();
				
				System.out.print(value+"     ");
			}
			System.out.println();
		}
		
		
		
		workbook.close();
		file.close();
		

	}

}
