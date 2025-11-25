package day26;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NoAlertException {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com");
		
		driver.findElement(By.id("alert1")).click();
		//Timeout exception will come if the element is not present in the web application
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));  //this line will see if the element is present in application with in 10 seconds
		wait.until(ExpectedConditions.alertIsPresent());
		
		
		
		driver.switchTo().alert().accept(); // without handling the alrert if you want go to the next step we will get the unhandled alert exception
		driver.findElement(By.id("ta1")).sendKeys("krishna");
		
		driver.quit();
	}

}
