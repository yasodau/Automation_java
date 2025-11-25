package day6;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com");
		
   	List<WebElement> link  = driver.findElements(By.className("_1ch8e_"));
		
		int size = link.size();
		
		System.out.println(size);
		Thread.sleep(2000);
		
		for(WebElement x : link) {
			System.out.println(x.getText());
			
		
		} 
		Thread.sleep(3000);
		 
		driver.quit();
		
	}
}