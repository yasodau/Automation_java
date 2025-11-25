package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Source {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://facebook.com");
		Thread.sleep(2000);
		
		driver.manage().window().maximize();
	    driver.findElement(By.id("email")).sendKeys("_Krishna9._");
	    driver.findElement(By.name("pass")).sendKeys("Deamon9@");
		driver.findElement(By.name("login")).click();
	}

}
