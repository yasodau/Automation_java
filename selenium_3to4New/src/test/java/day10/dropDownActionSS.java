package day10;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class dropDownActionSS {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
    	driver.get("https://www.facebook.com");
		
      driver.findElement(By.xpath("(//a[@role=\"button\"])[2]")).click();
	  
      WebElement element = driver.findElement(By.xpath("//input[@name=\'firstname\']"));
	  Actions act = new Actions(driver);
	  act.moveToElement(element).click().sendKeys("Yaasoda").perform();
	  
	 act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform(); 
	  
	  act.sendKeys("123456").perform();
	  
	  WebElement days = driver.findElement(By.xpath("//select [@id=\'day\']")); 
	  Select d= new Select(days);	  
	  d.selectByVisibleText("25");
	  
	  WebElement month = driver.findElement(By.xpath("//select [@id=\'month\']")); 
	  Select m= new Select(month);	  
	  m.selectByIndex(2);
	  
	  WebElement year = driver.findElement(By.xpath("//select [@id=\'year\']")); 
	  Select y= new Select(year);	  
	  y.selectByValue("2001");
	  
	  driver.findElement(By.xpath("(//input[@id=\"sex\"])[2]")).click();
	  
	  act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();  
	  act.sendKeys("1234567").perform();
	  act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform(); 
	  act.sendKeys("yasoda@1234").perform();
	  
       TakesScreenshot ts = (TakesScreenshot) driver;
	  
	  File src = ts.getScreenshotAs(OutputType.FILE);
	  
	  File dest = new File("D:\\JAVA_IDE\\selenium_3to4New\\screenshot\\photo7.png");
	  
	  Files.copy(src, dest);
	  
	  

	}

}
