package day3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tab {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
	    driver.get("https://www.instagram.com");
	    Thread.sleep(2000);
	    
	    driver.switchTo().newWindow(WindowType.TAB);
	    driver.get("https://www.facebook.com");
	    Thread.sleep(2000);
	    
	    driver.close();
	    Thread.sleep(2000);
	    
	    driver.quit();	}

}
