package day2;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Source_Code {
   public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	
	driver.get("https://www.google.com");

	driver.manage().window().maximize();
	Thread.sleep(2000);

	driver.navigate().to("https://www.amazon.in/");
	
	Thread.sleep(2000);
	
//	driver.switchTo().newWindow(WindowType.TAB);
//     	driver.get("https://www.flipkart.com");
	
	driver.navigate().to("https://www.youtube.com/");
	
	driver.navigate().back();
	Thread.sleep(2000);
	
	driver.navigate().forward();
	Thread.sleep(2000);
	
	driver.navigate().refresh();
	Thread.sleep(2000);
	
	String a = driver.getPageSource();
	System.out.println(a);
	//System.out.println(driver.getPageSource());
	
	String b = driver.getWindowHandle();
	System.out.println(b);
	//System.out.println(driver.getWindowHandle()); // it will gives the current web application id  https://www.amazon.in/
	
	String d = driver.getTitle();
	System.out.println(d);
//	System.out.println(driver.getTitle());
	
	String e = driver.getCurrentUrl();
	System.out.println(e);
//	System.out.println(driver.getCurrentUrl()); 
	
	driver.quit();
}
}
