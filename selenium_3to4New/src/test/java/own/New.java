 package own;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class New {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		
		String title = driver.getTitle();
		System.out.println(title);
		
		String url = driver.getCurrentUrl();
		System.out.println(url);	
	
		String pageSource = driver.getPageSource();
		System.out.println(pageSource);
		
		String windowHandle = driver.getWindowHandle();
		System.out.println(windowHandle);
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com");
		driver.navigate().to("https://www.instagram.com");
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
		driver.navigate().back();
		
		driver.findElement(By.id("email")).sendKeys("Yasoda");
		
		driver.close();
		
		driver.quit();
		
	}

}
