package home;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class sarada2 {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.amazon.com");
//	driver.switchTo().alert().accept();
	
	WebElement submit = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type=\"submit\"]")));
	button.click();
	driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("mobiles",Keys.ENTER);
	List<WebElement> ele = driver.findElements(By.xpath("//h2[@class=\"a-size-base-plus a-spacing-none a-color-base a-text-normal\"]"));
	for(WebElement eles:ele) {
	String mobile = eles.getText() ;
		if( mobile.contains("Samsung")) {
			System.out.println(mobile);
		}
	}
	
}
}
