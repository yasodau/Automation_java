 package day15;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class JavaScriptExecutorExapmle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		    WebDriver driver = new ChromeDriver();
		    driver.manage().window().maximize();
		    driver.get("https://naukri.com");
		    driver.findElement(By.linkText("Register")).click();
		    
		    Thread.sleep(2000);
		    JavascriptExecutor jse  = (JavascriptExecutor) driver;
		    
		    WebElement element1 = driver.findElement(By.xpath("//input[@id=\"mobile\"]"));
		    element1.sendKeys("12345678");
		    
		    jse.executeScript("document.body.style.zoom='200%';",element1);
		    Thread.sleep(3000);
		    
		    jse.executeScript("document.body.style.zoom='100%';",element1);

		    
    	}

}
