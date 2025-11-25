package own;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice{
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		
		driver.get("https://jqueryui.com/datepicker/");
		
		WebElement datePicker = driver.findElement(By.tagName("iframe"));    
		
		driver.switchTo().frame(datePicker);
		
		driver.findElement(By.xpath("//input[@id=\"datepicker\"]")).click();	
		
	    String year = "2024";
	    String month  = "August";
	    String date = "9";
	    
   	    while(true) {
	    
	    String currentYear = driver.findElement(By.xpath("//span[@class=\"ui-datepicker-year\"]")).getText();
	    
	    String currentMonth = driver.findElement(By.xpath("//span[@class=\"ui-datepicker-month\"]")).getText();
		
	    if(currentMonth.equals(month) && currentYear.equals(year) ) {
	    	break;	
	    }
	    
	     driver.findElement(By.xpath("//span[@class=\"ui-icon ui-icon-circle-triangle-w\"]")).click();	 
	     
	    }
   	    
	   List<WebElement> currntDate = driver.findElements(By.xpath("//table[@class=\"ui-datepicker-calendar\"]//tbody//tr/td"));
	    
	   for(WebElement dat : currntDate) {
		   
		  if( dat.getText().equals(date)){
			  
			  dat.click();
			  break;
		  }  
	   }
	   
	    
	}
}