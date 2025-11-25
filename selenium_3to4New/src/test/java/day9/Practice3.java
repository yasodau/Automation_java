package day9;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice3 {
	public static void main(String[] args) {
		int count = 0;
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
	List<WebElement> elements = driver.findElements(By.xpath("//input[@class=\"form-check-input\"  and  @type=\"checkbox\" ] "));
	
	for(WebElement x : elements) {
		x.click();
		count++;
		
		if (count == 4) {
			
			break;
			
		}
	}
	
	
	}

}
