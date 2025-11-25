package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice3 {

	public static void main(String[] args) throws InterruptedException {
		 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.navigate().to("https://www.facebook.com");
		
		driver.findElement(By.xpath("(//a[@role='button'])[2]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//input[@type=\'text\'])[1]")).sendKeys("Yasoda");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//input[@type=\'text\'])[2]")).sendKeys("Uppuganti");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//input[@type=\"radio\"])[2]")).click();	
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//input[@type=\'text\'])[5]")).sendKeys("yasoda@gmail.com");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("Deamon9@");
		
		  																																								  
		 
		
	}

}
