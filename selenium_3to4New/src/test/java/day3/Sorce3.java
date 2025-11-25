package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sorce3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Gmail")).click(); 
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com");
		

	}

}
