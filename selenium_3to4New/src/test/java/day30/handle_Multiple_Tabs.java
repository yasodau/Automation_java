package day30;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class handle_Multiple_Tabs {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		String parent = driver.getWindowHandle();
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.google.com");
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.instagram.com");
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.flipkart.com");
		
		Set<String> allTabs = driver.getWindowHandles();
		for(String tab:allTabs) {
			driver.switchTo().window(tab);
			System.out.println("now opened: "+driver.getTitle());
		}
		//back to parent tab
		driver.switchTo().window(parent);
		System.out.println("back to parent TAB : "+driver.getTitle());
		
	}

}
