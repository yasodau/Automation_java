package day22;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class datePicker {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.jqueryui.com/datepicker/");
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		String MoNth = "March";
		String Year = "2024";
		String Date = "25";
		
		while(true) {
			 String CurentMonth = driver.findElement(By.xpath("//span[@class=\"ui-datepicker-month\"]")).getText();
			 String CurrentYear = driver.findElement(By.xpath("//span[@class=\"ui-datepicker-year\"]")).getText();
			
			if(CurentMonth.equals(MoNth) && CurrentYear.equals(Year)) {
				break;
			}
			else {
				driver.findElement(By.xpath("//span[@class=\"ui-icon ui-icon-circle-triangle-w\"]")).click();
			}
		}
		
	   List<WebElement> element = driver.findElements(By.xpath("//table[@class=\"ui-datepicker-calendar\"]//td"));
	
		for(WebElement x: element) {
			String CurrentDate = x.getText();
			if(CurrentDate.equals(Date)) {
				x.click();
				break;
			}
		}
		
		
	}
}
