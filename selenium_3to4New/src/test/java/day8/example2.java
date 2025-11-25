  package day8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class example2{
	public static void main(String[] args) throws InterruptedException {
 		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize(); 
		
		driver.get("https://www.facebook.com");
			
		driver.findElement(By.xpath("(//a[@role='button'])[2]")).click();
		
		driver.findElement(By.xpath("(//input[@type=\"text\"])[1] ")).sendKeys("yasoda");
		
		driver.findElement(By.xpath("(//input[@type=\"text\"])[2] ")).sendKeys("1234567");
		
		driver.findElement(By.xpath("(//input[@id='sex'])[2]")).click();
		
		
		WebElement day = driver.findElement(By.xpath("//select[@id='day']"));		
		Select s = new Select(day);
		s.selectByVisibleText("25");
		Thread.sleep(2000);
		  
		WebElement month = driver.findElement(By.xpath("//select[@name='birthday_month']"));
		Select m= new Select(month);
		m.selectByIndex(2);
		Thread.sleep(2000);

		WebElement year = driver.findElement(By.xpath("//select[@name='birthday_year']"));
		Select y= new Select(year);
		y.selectByVisibleText("2001");
		
		driver.findElement(By.xpath("(//input[@type=\"text\"])[5]")).sendKeys("8765432");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@id='password_step_input']")).sendKeys("8765432");
		
		driver.findElement(By.name("websubmit")).click();
		
		
	}
}