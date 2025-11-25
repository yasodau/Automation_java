      package day23;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingTheCookies {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com");
		
		//How to get the cookies
		Set<Cookie> cookies = driver.manage().getCookies();
		System.out.println("Number of cookies in the page : "+cookies.size());
		//how to print the cookies
     	//System.out.println(cookie);
		for(Cookie cookie:cookies) { 
			System.out.println(cookie.getName()+":"+cookie.getValue());
		}
		
		//how to add the cookies
		Cookie cookieObj = new Cookie("yasoda","manchodu");
		driver.manage().addCookie(cookieObj);
		cookies = driver.manage().getCookies();
		System.out.println("Number of cookies in the Page : "+cookies.size());
		
		//how to delete the specific cookie
		driver.manage().deleteCookieNamed("yasoda");
		cookies=driver.manage().getCookies();
		System.out.println("Number of cookies in the page : "+cookies.size());
		
		//how to delete all the cookies
		driver.manage().deleteAllCookies();
		cookies=driver.manage().getCookies();
		System.out.println("Number of cookies in the page : "+cookies.size());
		
		
	}
}
