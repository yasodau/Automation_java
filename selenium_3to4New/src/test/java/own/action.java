package own;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class action {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.google.com");
	WebElement textBox = driver.findElement(By.xpath("//textarea[@title=\"Search\"]"));
	Actions act = new Actions(driver);
	act.moveToElement(textBox).keyDown(Keys.SHIFT).sendKeys("Yasoda").keyUp(Keys.SHIFT).perform();	
}
}
