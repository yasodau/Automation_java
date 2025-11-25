package own;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class cost_print {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com");
	
		driver.findElement(By.xpath("//input[@name=\"q\"]")).sendKeys("mobiles under 20000",Keys.ENTER);
		
		WebElement name = driver.findElement(By.xpath("(//div[contains(@class,\"KzDlHZ\")])[1]"));
		
		String mobileName = name.getText();
		
		WebElement price = driver.findElement(By.xpath("(//div[contains(@class,\"Nx9bqj _4b5DiR\")])[1]"));
		
		String mobilePrice = price.getText();
		
		System.out.println(mobileName);
		System.out.println(mobilePrice);

		String path = "D:\\JAVA_IDE\\selenium_3to4New\\excelSheets\\Task.xlsx";
		
		FileInputStream fi = new FileInputStream(path);
		XSSFWorkbook workbook = new XSSFWorkbook(fi);
		XSSFSheet sheet = workbook.getSheet("sheet1");
		if(sheet == null) {
			sheet = workbook.createSheet("sheet1");
		}
		XSSFRow row = sheet.createRow(1);
		XSSFCell cell = row.createCell(0);
		cell.setCellValue("Mobile Name");
		cell= row.createCell(1);
		cell.setCellValue("Mobile Price");
		
		XSSFRow row1 = sheet.createRow(2); 
		XSSFCell cell1 = row1.createCell(0);
		cell1.setCellValue(mobileName);
		cell1 = row1.createCell(1);
		cell1.setCellValue(mobilePrice);
		
//		sheet.autoSizeColumn(0);
//		sheet.autoSizeColumn(1);
		
		try(FileOutputStream fo = new FileOutputStream(path)){
			workbook.write(fo);
		}
	
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
		

	}

}
