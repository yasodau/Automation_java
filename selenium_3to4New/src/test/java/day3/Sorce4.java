package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sorce4 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver  = new ChromeDriver();
		
		
		
		driver.get("https://www.facebook.com");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
		driver.findElement(By.id("email")).sendKeys("Krishna");
		
		WebElement password = driver.findElement(By.id("pass"));
		password.sendKeys("1234");
		Thread.sleep(2000);
		
		password.clear();
		Thread.sleep(2000);
		
		password.sendKeys("5678");

	}

}
