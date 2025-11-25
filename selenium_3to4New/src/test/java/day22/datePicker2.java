package day22;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class datePicker2 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.jqueryui.com/datepicker/");
		driver.switchTo().frame(0);
		driver.findElement(By.id("datepicker")).click();
	String Month = "July";
	String year = "2025";
	String Date = "25";
	
	while(true){
		String MonthYear = driver.findElement(By.xpath("//div[@class=\"ui-datepicker-title\"]")).getText();
		String arr[] = MonthYear.split(" ");
		String mon=arr[0];
		String yr = arr[1];
		
		if(mon.equalsIgnoreCase(Month)&&yr.equals(year)) {
			break;
		}
		else {
			driver.findElement(By.xpath("//span[@class=\"ui-icon ui-icon-circle-triangle-w\"]")).click();
		}
	}
	List<WebElement> CurrentDate = driver.findElements(By.xpath("//table[@class=\"ui-datepicker-calendar\"]//td"));
	for(WebElement ele:CurrentDate) {
		String da = ele.getText();
		if(da.equals(Date)) {
			ele.click();
			break;
		}
	}
		
	}
}
