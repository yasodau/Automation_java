package own;

import java.awt.AWTException;
import java.awt.Robot;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class GooglePractice {

	public static void main(String[] args) throws AWTException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com");
		driver.navigate().to("https://www.facebook.com");
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
		
		driver.findElement(By.xpath("(//a[normalize-space()='Create new account'])[1]")).click();
		
		driver.findElement(By.xpath("//input[@name=\"firstname\"]")).sendKeys("yasoda",Keys.TAB,"uppuganti");
		
		WebElement element = driver.findElement(By.xpath("(//select[@id='day'])[1]"));
		Select Date = new Select(element);
		Date.selectByIndex(24);
		
		WebElement element1 = driver.findElement(By.xpath("//select[@name=\"birthday_month\"]"));
		Select Month = new Select(element1);
		Month.selectByVisibleText("Mar");
		
		WebElement element2 = driver.findElement(By.xpath("//select[@id=\'year\']"));
		Select Year = new Select(element2);
		Year.selectByValue("2001");
		
		driver.findElement(By.xpath("(//input[@id=\'sex\'])[2]")).click();
		
		Actions act = new Actions(driver);
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();	
		act.sendKeys("Yasosda@gmail.com").perform();
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		act.sendKeys("12345678").perform();
		
		
	}

}
