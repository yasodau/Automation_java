package home;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class sarada {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get(" ");
	driver.switchTo().frame(3);
	driver.findElement(By.id(null)).click();
	driver.findElement(By.id(null)).sendKeys("yasoda",Keys.TAB,"krishna",Keys.ENTER);
	
}
}
