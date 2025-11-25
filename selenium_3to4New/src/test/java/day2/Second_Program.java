package day2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Second_Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com");
		
		String a = driver.getTitle();
		
	//	System.out.println(driver.getTitle());
		
		System.out.println(a);
		
		driver.quit();
	}

}
