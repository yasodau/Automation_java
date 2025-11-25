  package day18;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class XLSheetoGet {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream fs = new FileInputStream("C:\\Users\\kittu\\OneDrive\\Desktop\\Book1.xlsx");
		
		Workbook wb = WorkbookFactory.create(fs);
		
		String data = wb.getSheet("sheet1").getRow(0).getCell(0).getStringCellValue();
		
		System.out.print(data);
	
		String data1= wb.getSheet("sheet1").getRow(0).getCell(1).getStringCellValue();
		
		
		System.out.println(":"+data1);
		
	}
	
}
