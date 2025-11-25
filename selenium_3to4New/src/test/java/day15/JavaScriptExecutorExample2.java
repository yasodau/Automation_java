
package day15;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorExample2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver =  new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://naukri.com");
		
	   driver.findElement(By.linkText("Register")).click();
	   
	   Thread.sleep(2000);
	   
	   JavascriptExecutor jse = (JavascriptExecutor) driver;
	   
	   jse.executeScript("Window.ScrollBy(0,2000)");
	   Thread.sleep(2000);
	   jse.executeScript("Window.ScrollBy(0,1000)");

	}

}
