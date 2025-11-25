package home;

import java.io.FileOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class sardaa4 {

	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 int rowNum = 1;
		 
		 driver.get("https://www.amazon.in/");
		 driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]")).sendKeys("shirts",Keys.ENTER);
		 List<WebElement> names = driver.findElements(By.xpath("//h2[@class=\"a-size-mini s-line-clamp-1\"]"));
		 List<WebElement> prices = driver.findElements(By.xpath("//span[@class=\"a-price-whole\"]"));
		 String header[]= { "nameOfShirt","Price"};
		 Workbook workbook = new XSSFWorkbook();
			Sheet sheet = workbook.createSheet("UserData1");
			//Create a header row
			Row headerRow = sheet.createRow(0);
			for(int i = 0;i<header.length;i++) {
				Cell cell = headerRow.createCell(i);
				cell.setCellValue(header[i]);
			}
			
	
//		for(WebElement name:names) {
//				String individualName = name.getText();
//			System.out.println(individualName);
//			Row r = sheet.createRow(rowNum++);
//			 Cell cell = r.createCell(0);
//			 cell.setCellValue(individualName);
//			}			
//		for(WebElement price:prices) {
//			String individualPrice = price.getText();
//			System.out.println(individualPrice);
//			 Row r = sheet.createRow(rowNum++);
//			 Cell cell = r.createCell(0);
//			 cell.setCellValue(individualPrice);
//		}
		
	
			int products = Math.min(names.size(),prices.size());
			
			for(int i =0;i<products;i++) {
				String name = names.get(i).getText();
				String price = prices.get(i).getText();
				
				System.out.println(name +"  |  "+price);
				
				Row r = sheet.createRow(rowNum++);
				Cell c = r.createCell(0);
				c.setCellValue(name);
				c=r.createCell(1);
				c.setCellValue(price);
			}
			
			
		for(int i = 0;i<header.length;i++) {
			sheet.autoSizeColumn(i);
		}
		
		try{
			FileOutputStream file = new FileOutputStream("C:\\Users\\kittu\\OneDrive\\Desktop\\output.xlsx");
			workbook.write(file);
			file.close();
			workbook.close();
			
			System.out.println("excel sheet created succesfully");
			
		}
		catch(Exception e) {
			e.printStackTrace();
		} 
		
			
      }
			
	}
				

	

