

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actions {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		
		WebElement gmail = driver.findElement(By.xpath("(//a[@class=\"gb_X\"])[1]"));
		
		
		Actions ac = new Actions(driver);
		ac.moveToElement(gmail).perform();
		ac.click().perform();
		
	}
}
