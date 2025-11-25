package day7;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class example{
	public static void main(String[] args) throws InterruptedException {
		@SuppressWarnings("unused")
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.flipkart.com");
		
		List<WebElement> elements = driver.findElements(By.tagName("div"));
		
		int size = elements.size();
		System.out.println(size);
		Thread.sleep(2000);
		
		for(WebElement x :elements ) {
			System.out.println(x.getText());
		}
		
	}
}
