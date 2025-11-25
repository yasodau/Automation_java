import java.time.Duration;
import org.openqa.selenium.Alert;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingAlertsInDifferentWays {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.findElement(By.xpath("//button[@id=\"alertBtn\"]")).click();
		Thread.sleep(5000);
//		Alert alert = driver.switchTo().alert();
//		alert.accept();
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
//		alert.accept();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		try {
		js.executeScript("window.alert=function{};");
		}
		catch(Exception e) {
			
		}
	}
}
