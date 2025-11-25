package day28;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class writeInExcel {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		// TODO Auto-generated method stub
		try {
			FileInputStream file = new FileInputStream("C:\\Users\\kittu\\OneDrive\\Desktop\\output.xlsx");
			XSSFWorkbook workbook = new XSSFWorkbook(file);
			XSSFSheet sheet = workbook.getSheet("sheet1");	        
			if(sheet == null) {
				sheet = workbook.createSheet("sheet1");
			}		
			XSSFRow row = sheet.createRow(1);
			XSSFCell cell = row.createCell(0);
			cell.setCellValue("hello");
			cell=row.createCell(1);
			cell.setCellValue("excel");
			
			try(FileOutputStream fos = new FileOutputStream("C:\\Users\\kittu\\OneDrive\\Desktop\\output.xlsx")){
				workbook.write(fos);
			}
			System.out.println("data written successfull");	
	}
		catch(Exception e) {
		e.printStackTrace();
	}
	}
	}
