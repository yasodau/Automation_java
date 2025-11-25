package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice2{
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getPageSource());
		System.out.println(driver.getWindowHandle());
		System.out.println(driver.getWindowHandles());
		
		driver.navigate().to("https://www.youtube.com");
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		
		driver.navigate().to("https://www.instagram.com");
		Thread.sleep(2000);
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://testautomationpractice.blogspot.com/");
		
		@SuppressWarnings("unused")
		WebElement validName = driver.findElement(By.id("name"));
		validName.sendKeys("Krishna");
		Thread.sleep(2000);
		validName.clear();
		Thread.sleep(2000);
		validName.sendKeys("Yasoda Krishna");
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("input.form-control[placeholder=\"Enter EMail\"]")).sendKeys("yasoda@gmail.com");	
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("#phone")).sendKeys("9390418651");
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("textarea#textarea")).sendKeys("6-36/2");
		
		driver.findElement(By.name("gender")).click(); 
		
		
	}
}