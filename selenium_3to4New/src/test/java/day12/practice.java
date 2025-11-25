package day12;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice{
	public static void main(String[] args) throws InterruptedException {
		
	
	WebDriver driver = new ChromeDriver();  
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.get("https://demo.automationtesting.in/Alerts.html");
	driver.findElement(By.xpath("//button[@class=\"btn btn-danger\"]")).click();
	driver.switchTo().alert().accept();
	
	driver.findElement(By.xpath("(//a[@class=\"analystic\"])[2]")).click();
	driver.findElement(By.xpath("//button[@class=\"btn btn-primary\"]")).click();
	driver.switchTo().alert().dismiss();
	
	driver.findElement(By.xpath("(//a[@class=\"analystic\"])[3]")).click();
	driver.findElement(By.xpath("//button[@class=\"btn btn-info\"]")).click();
	driver.switchTo().alert().sendKeys("krishna");
	driver.switchTo().alert().accept();
	
	Thread.sleep(2000);


	
	}
}