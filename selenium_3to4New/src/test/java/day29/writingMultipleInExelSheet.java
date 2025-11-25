package day29;

import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;



public class writingMultipleInExelSheet {
	public static void main(String[] args) {
		String header[]= { "FirstName","LastName","UserName","Password"};
		String data[][]= {
				{"yasoda","Krishna","yasodau","12345"},
				{"krishna","uppuganti","krishnau","1234"}};
		
	    Workbook workbook = new XSSFWorkbook();
	    
	    Sheet sheet = workbook.getSheet("UserData1");
	    if(sheet == null ){
		 sheet = workbook.createSheet("UserData1");
	    }
		//Create a header row
		Row headerRow = sheet.createRow(0);
		for(int i = 0;i<header.length;i++) {
			Cell cell = headerRow.createCell(i);
			cell.setCellValue(header[i]);
		}
		
		//fil data in to the rows
		for(int i = 0; i<data.length;i++) {
			Row row = sheet.createRow(i+1);
			for(int j = 0;j<data[i].length;j++) {
				row.createCell(j).setCellValue(data[i][j]);
			}
		}
		
		//autosize
		for(int i = 0;i<header.length;i++) {
			sheet.autoSizeColumn(i);
		}
		 
		//write to file
		try{
			FileOutputStream fileout = new FileOutputStream("C:\\Users\\kittu\\OneDrive\\Desktop\\Book1.xlsx");
			workbook.write(fileout);
			workbook.close(); 
			
			System.out.println("excel file created succesfully");
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		

}
}
