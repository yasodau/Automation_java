package day13;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Waits {
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//button[@id=\"btn1\"]")).click();
		
		driver.findElement(By.xpath("(//input[@id=\"txt1\"])[1]")).sendKeys("Krishna");
		
		
		driver.findElement(By.xpath("//button[@id=\"btn2\"]")).click();		
		driver.findElement(By.xpath("(//input[@id=\"txt2\"])[1]")).sendKeys("yasoda");
	
		
		
	}
}
