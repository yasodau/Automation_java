package day10;

import java.time.Duration;



import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;


public class BookingTicket {

	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver  = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.goibibo.com/");

		driver.findElement(By.xpath("//span[@class='logSprite icClose']")).click();
		
	    WebElement BoardingPoint = driver.findElement(By.xpath("(//div[@class='sc-12foipm-2 eTBlJr fswFld '])[1]"));
	
		Actions act = new Actions(driver);
		
    	act.moveToElement(BoardingPoint).click().perform();
    	
		act.sendKeys("DEL").perform();
		
    	driver.findElement(By.xpath("(//div[@class='sc-12foipm-32 jVTqNw'])[1]")).click();
		
		WebElement DropingPoint = driver.findElement(By.xpath("//input[@type='text']"));
		
    	act.moveToElement(DropingPoint).sendKeys("HYD").perform();
    	
    	driver.findElement(By.xpath("(//DIV[@class=\'sc-12foipm-32 jVTqNw\'])[1]")).click();
	
    	
		driver.findElement(By.xpath("(//div[@class=\'sc-12foipm-2 eTBlJr fswFld \'])[3]")).click();
  	  
		
		
	
	    driver.findElement(By.xpath("//div[@aria-label=\'Thu Aug 28 2025\']")).click();
	    
	    driver.findElement(By.xpath("(//div[@class=\'sc-12foipm-2 eTBlJr fswFld \'])[5]")).click();
	    
	    driver.findElement(By.xpath("(//span[@class=\'sc-12foipm-51 kZvHQU\'])[2]")).click();
	    
	    driver.findElement(By.xpath("(//span[@class=\'sc-12foipm-51 kZvHQU\'])[4]")).click();
	    
	    driver.findElement(By.linkText("Done")).click();
	    
	    driver.findElement(By.xpath("//span[@class=\'sc-12foipm-72 ezNmSh\']")).click();
	    
	    
	    WebElement element = driver.findElement(By.xpath("//span[@data-testid=\"coachmark-overlay-button\"]")); 
		element.click();
		
		WebElement element1 = driver.findElement(By.xpath("(//input[@id=\'listingFilterCheckbox\'])[4]"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", element1);
		Thread.sleep(2000);
		
		WebElement element2 = driver.findElement(By.xpath("(//input[@id=\'listingFilterCheckbox\'])[3]"));
		js.executeScript("arguments[0].click()", element2);
		Thread.sleep(2000);
		
		WebElement element3 = driver.findElement(By.xpath("(//div[@class=\'appendBottom12 filterTimeSlots \'])[2]"));
		js.executeScript("arguments[0].click()", element3);
		
		

	}
		

	}   
