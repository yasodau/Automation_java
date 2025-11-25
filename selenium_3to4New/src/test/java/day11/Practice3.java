package day11;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Practice3 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		
		driver.switchTo().frame(2);
		
		WebElement innerIframe = driver.findElement(By.tagName("iframe"));
		
		driver.switchTo().frame(innerIframe);
		
		driver.findElement(By.xpath("(//div[@class=\"AB7Lab Id5V1\"])[1]")).click();
		
		driver.findElement(By.xpath("(//div[@class=\"uHMk6b fsHoPb\"])[1]")).click();
		
		WebElement dropDown = driver.findElement(By.xpath("//div[@class=\"MocG8c HZ3kWc mhLiyf LMgvRb KKjvXb DEh1R\"]"));
		
		dropDown.click();
			
		
		  WebElement dropdown =  driver.findElement(By.xpath("//div[@role='listbox']"));
	        dropdown.click();
	        
	        
	        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	        WebElement dr1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[@class=\\\"vRMGwf oJeWuf\\\"])[5]")));
	        dr1.click();
	     // driver.findElement(By.xpath("(//span[@class=\"vRMGwf oJeWuf\"])[5]")).click();
	      
		
	      Thread.sleep(3000);
		driver.quit();
		
	

		
		
	}
}
