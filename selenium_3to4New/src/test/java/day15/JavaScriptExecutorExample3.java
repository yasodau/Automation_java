package day15;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorExample3 {
	 
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver =  new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://naukri.com");
		
	   driver.findElement(By.linkText("Register")).click();
	   
	   Thread.sleep(2000);
	   WebElement iamexp=driver.findElement(By.xpath("(//div[@class='focusable optionWrap'])[1]")); 
	   
	   JavascriptExecutor jse = (JavascriptExecutor) driver;
	   jse.executeScript("argument[0].click()",iamexp);
	}

}
