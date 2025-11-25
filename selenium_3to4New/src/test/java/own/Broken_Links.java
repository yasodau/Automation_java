package own;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Broken_Links {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com");
		List<WebElement> element = driver.findElements(By.tagName("a"));
		
		System.out.println("Total no of broken links : "+element.size());
		int NoOfBrokenLinks = 0;
		int NoOfNotaBrokenLinks = 0;
		
		for(WebElement x:element) {
			String text = x.getAttribute("href");
			
			if(text == null || text.isEmpty()) {
				System.out.println("there are no links in the attribute");
				continue;
				
			}
			try {
				URL link = new URL(text);
				HttpURLConnection conn = (HttpURLConnection) link.openConnection();
				conn.connect();
				
				if(conn.getResponseCode()>400) {
					System.out.println("Broken Links" + text);
					NoOfBrokenLinks++;
					
				}
				else {
					System.out.println("not a Broken Links"+text);
					NoOfNotaBrokenLinks++;
					
				}
			}
			catch(Exception e) {
				
			}
		}
		System.out.println("Total no of broken links"+NoOfBrokenLinks);
	}

}
