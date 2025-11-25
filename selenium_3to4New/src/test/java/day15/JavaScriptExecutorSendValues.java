package day15;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorSendValues {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		
		WebElement element = driver.findElement(By.id("email"));	
		JavascriptExecutor js = (JavascriptExecutor) driver;
	//	js.executeScript("arguments[0].value = 'yasoda';", element); 
		
	//	js.executeScript("document.getElementById('email').value='admin'", args)
		
		js.executeScript("document.getElementById('email').clcik();",element );

	}
	
}
