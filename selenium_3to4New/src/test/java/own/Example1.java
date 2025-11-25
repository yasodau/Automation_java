  package own;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Example1 {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com");
		List<WebElement> elements = driver.findElements(By.tagName("a"));
		System.out.println("total no of links : "+elements.size());
		int numberofbrokenlinks = 0;
		int notabrokenlinks = 0;
		
		for(WebElement x:elements) {
			
			String text = x.getAttribute("href");
			
			if(text == null || text.isEmpty()) {
				System.out.println("there are no links in the href Atrribute");
				continue;
				
			}
			try{
				URL links = new URL(text);
				HttpURLConnection conn = (HttpURLConnection) links.openConnection();
				conn.connect();
				
				if(conn.getResponseCode()>400) {
					System.out.println("Broken links :"+text);
					numberofbrokenlinks++;
				}
				else {
					System.out.println("not broken links : "+text);
					notabrokenlinks++;
				}
			}
			catch(Exception e) {
				
			}
		}
		System.out.println("total no of broken links"+numberofbrokenlinks);
		
		System.out.println("total no of NOT broken links"+notabrokenlinks);
		
	}

}
