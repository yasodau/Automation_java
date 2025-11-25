package day33;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OverLoadingExample {
	 public static WebDriver driver;
	 
	 public  void enterText(By locator, String text) {
		 	driver.findElement(locator).sendKeys(text);
		 
	 }
	 public  void enterText(By locator, int number) {
		 driver.findElement(locator).sendKeys(String.valueOf(number));
	 }
	 
	 public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		
		
		OverLoadingExample onj = new OverLoadingExample();
		onj.enterText(By.id("email"), "yasoda");
		onj.enterText(By.id("pass"), 1234);
		
	}
}
