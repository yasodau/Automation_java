package day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Deao {        // class depends on main methodn 
	  public static void main(String[] args) throws InterruptedException {
		  
		  
		  WebDriver driver = new ChromeDriver();   // open the chrome
		  
		  
		  driver.get("https://www.facebook.com");   // open application 
		  driver.manage().window().maximize();   // maximize windows
		  Thread.sleep(2000);
		  
		  driver.manage().window().minimize();
		  Thread.sleep(2000);
		  
		  driver.manage().window().maximize();
		  Thread.sleep(2000);
		  
		  driver.navigate().to("https://www.amazon.in/");  // open the application
		  Thread.sleep(2000);
		  
		  driver.navigate().back();  // for back navigation 
		  Thread.sleep(2000);
		  
		  driver.navigate().forward();  // for forward navigation
		  Thread.sleep(2000);           // for time to jump from one page to another page 
		  
		  driver.navigate().refresh();  // for refresh the page
		  Thread.sleep(2000);
		  
		  //driver.close();  when we use close method we get java.net.SocketException  this error
		  
		  driver.quit();
		  
		  
	}

}
