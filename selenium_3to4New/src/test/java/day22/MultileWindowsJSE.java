package day22;

import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultileWindowsJSE {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		String mainWindow = driver.getWindowHandle(); 
		
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.open('https://www.facebook.com')");
		jse.executeScript("window.open('https://www.facebook.com')"); 
		jse.executeScript("window.open('https://www.facebook.com')");
	
		
		Set<String> allwindows = driver.getWindowHandles();
		 
		for (String window : allwindows) {
			if (!window.equals(mainWindow)) {   
				driver.switchTo().window(window); 
				driver.close();
			}		 
		}
		driver.switchTo().window(mainWindow);
		System.out.println("Only main window is open .title :"+driver.getTitle());

	}

}    