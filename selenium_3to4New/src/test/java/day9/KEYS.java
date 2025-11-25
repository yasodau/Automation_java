package day9;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class KEYS{
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		 
		driver.get("https://www.facebook.com");
		
	  driver.findElement(By.xpath("//input[@class='inputtext _55r1 _6luy']")).sendKeys("krishna",Keys.TAB,"YASODA",Keys.ENTER);
	  
	}
}