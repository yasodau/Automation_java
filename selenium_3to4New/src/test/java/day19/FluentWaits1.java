package day19;

import java.time.Duration;
    


import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;  
import org.openqa.selenium.support.ui.Wait;

import com.google.common.base.Function;

public class FluentWaits1 {

	public static void main(String[] args) {    
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com");
		driver.findElement(By.xpath("//button[@class=\"dropbtn\"]")).click();
		
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(1))
				.ignoring(NoSuchElementException.class);
		
		WebElement facebookoptions = wait.until(new Function<WebDriver,WebElement>(){ 
			public WebElement apply(WebDriver driver) {
				
				return driver.findElement(By.linkText("Facebook"));
				
			}
		});
		
		facebookoptions.click();
	}

}