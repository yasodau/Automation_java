package day25;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebdriverException {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com");
		
		try {
			
			driver.findElement(By.id("alert123")).click();
			driver.findElement(By.id("ta1")).sendKeys("ta1");
			
		}
		catch(Exception e){
			
			System.out.println("NoSuchElementException got handle here");
			
		}
		driver.findElement(By.id("ta1")).sendKeys("yasoda");
	}

}
