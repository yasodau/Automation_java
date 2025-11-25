package day9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Example7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/HTML/html5_draganddrop.asp");
		
		WebElement drag = driver.findElement(By.xpath("(//img[@id=\'img1\'])[1]"));
			
		WebElement drop = driver.findElement(By.xpath("(//div[@id=\'div2\'])[1]"));
		
		Actions ac = new Actions(driver);
		
		ac.dragAndDrop(drag, drop).perform();
		

	}

}
