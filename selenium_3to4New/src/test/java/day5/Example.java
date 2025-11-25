package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Example {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com");
		
		String sc = driver.getTitle();
		System.out.println(sc);
		
		if(sc.equals("Goolgle")) {
			System.out.println("actual meets expected");
		}
		else {
			System.out.println("Actual not meets Expected");
		}
		
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.instagram.com");
		String s = driver.getCurrentUrl();
		System.out.println(s);
		System.out.println(driver.getWindowHandle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder=\"Email address or phone number\"]")).sendKeys("Yasoda");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder=\"Password\"]")).sendKeys("Yasoda");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[@name=\"login\"]")).click();
		Thread.sleep(2000);    
		
	}

}
