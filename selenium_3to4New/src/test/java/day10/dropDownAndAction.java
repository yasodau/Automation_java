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
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class dropDownAndAction {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver() ;
		
		driver.get("https://www.facebook.com");	
		driver.findElement(By.xpath("(//a[@role=\"button\"])[2]")).click();		
		driver.findElement(By.xpath("//input[@name=\"firstname\"]")).sendKeys("yasoda",Keys.TAB,"Uppuganti");
	    Thread.sleep(2000);
	    
	    WebElement day = driver.findElement(By.xpath("//select[@aria-label=\'Day\']"));
	    Select d = new Select(day);
	    d.selectByVisibleText("25");
	    
        WebElement month = driver.findElement(By.xpath("//select[@aria-label=\'Month\']"));
	    Select m = new Select(month);
	    m.selectByVisibleText("Mar");	    
	    
        WebElement year= driver.findElement(By.xpath("//select[@id=\'year\']"));
	    Select y = new Select(year);
	    y.selectByVisibleText("2001");    
	    
	    driver.findElement(By.xpath("(//input[@id=\'sex\'])[2]")).click();
	    driver.findElement(By.xpath("(//input[@type=\"text\"])[5]")).sendKeys("72827819735",Keys.TAB,"Deamon@");
	    
	    TakesScreenshot ts = (TakesScreenshot) driver;    
	    File src = ts.getScreenshotAs(OutputType.FILE);	    
	    File dest = new File("D:\\JAVA_IDE\\selenium_3to4New\\screenshot\\facebook1.png");	    
	    Files.copy(src, dest);
	     
	    
	    WebElement img = driver.findElement(By.xpath("(//button[@type=\'submit\'])[1]"));  
	    File src1 = img.getScreenshotAs(OutputType.FILE);	    
	    File dest1 = new File("D:\\JAVA_IDE\\selenium_3to4New\\screenshot\\facebook2.png");	    
	    Files.copy(src1, dest1);
	     

	}

}
