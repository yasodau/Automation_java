package day9;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestPractice {

	public static void main(String[] args) throws AWTException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.get("https:www.facebook.com");
		
	 WebElement	element =driver.findElement(By.xpath("//input[@id=\"email\"]"));
	
	// USING ACTION CLASS
	 Actions act = new Actions(driver); 
	 act.moveToElement(element).sendKeys("yasoda krishna").perform();
	 
	//USING KEYS CLASS 
	 element.sendKeys(Keys.TAB,"1234567 ");
	 
	//USING Robot class
	  
	 Robot r = new Robot();
	 r.keyPress(KeyEvent.VK_ENTER);
	 
		 
		

	}

}
