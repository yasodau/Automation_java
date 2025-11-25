package home;


import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.google.common.io.Files;


public class Registration {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://adactinhotelapp.com/Register.php");
		
		driver.findElement(By.cssSelector("#username")).sendKeys("yasoda");
		driver.findElement(By.cssSelector("#password")).sendKeys("Krishna@12");
		driver.findElement(By.cssSelector("#re_password")).sendKeys("Krishna@12");
		driver.findElement(By.xpath("//input[@id=\"full_name\"]")).sendKeys("yasoda krishna");
		driver.findElement(By.xpath("//input[@id=\"email_add\"]")).sendKeys("yasoda.krishna@gmail.com");
		driver.findElement(By.cssSelector("#tnc_box")).click();
		driver.findElement(By.cssSelector("#Submit")).click();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("C:\\Users\\kittu\\OneDrive\\Desktop\\screenshots\\adactin.png");
		Files.copy(src, dest);
		
	}
}
