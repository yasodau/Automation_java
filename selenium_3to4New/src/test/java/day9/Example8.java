package day9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Example8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com");
		
		WebElement gmail = driver.findElement(By.xpath("(//a[@class=\'gb_X\'])[1]"));
		
		Actions d = new Actions(driver);
		
		d.moveToElement(gmail).click().perform();
		

	}

}
