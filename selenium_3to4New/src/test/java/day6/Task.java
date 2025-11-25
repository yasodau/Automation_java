package day6;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com");
		
		driver.navigate().to("https://instagram.com");
		
		String title = driver.getTitle();
		System.out.println(title);
		
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		String address = driver.getWindowHandle();
		System.out.println(address);
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://facebook.com");
		
	  List<WebElement> list = driver.findElements(By.tagName("a"));
	  
	  
	  System.out.println("size of elements : "+list.size());
	  
	  for(WebElement x :list) {
		  System.out.println("elements names : "+x.getText());  
	  }
	  
	  Thread.sleep(3000);
	  driver.close();
	 
	  Thread.sleep(3000);
	  driver.quit();

	}

}
