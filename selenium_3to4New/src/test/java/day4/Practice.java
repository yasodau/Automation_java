package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.findElement(By.cssSelector("input#name")).sendKeys("Yasoda Krishna");
	//	driver.findElement(By.cssSelector("#name")).sendKeys("Krishna");
		
		
        driver.findElement(By.cssSelector("input[placeholder=\"Enter EMail\"]")).sendKeys("yasoda@gmail.com");
    //    driver.findElement(By.cssSelector("[placeholder=\"Enter EMail\"]")).sendKeys("yasoda@gmail.com");
        
        
        driver.findElement(By.cssSelector("input.form-control[placeholder=\"Enter Phone\"]")).sendKeys("12345"); 
    //    driver.findElement(By.cssSelector(".form-control[placeholder=\"Enter Name\"]")).sendKeys("12345");
        
        driver.findElement(By.id("textarea")).sendKeys("6-36/2");

        driver.findElement(By.id("male")).click();
        driver.findElement(By.id("monday")).click();
         
		
	}
}
