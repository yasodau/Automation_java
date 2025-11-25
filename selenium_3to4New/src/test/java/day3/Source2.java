package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Source2 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		 
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("name")).sendKeys("krishna");
		driver.findElement(By.id("email")).sendKeys("k@1");
		driver.findElement(By.id("phone")).sendKeys("7287819735");
		driver.findElement(By.id("textarea")).sendKeys("6-36/2");
		driver.findElement(By.id("country")).sendKeys("india");
		driver.findElement(By.id("male")).click();
		driver.findElement(By.id("sunday")).click();
		driver.findElement(By.id("colors")).click();
	    driver.findElement(By.id("animals")).click();
	    driver.findElement(By.id("datepicker")).sendKeys("03/0/2001");
		   	
		
		}

}
