package day14;


import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("http://www.deadlinkcity.com");
		
		List<WebElement> links = driver.findElements(By.tagName("a")); 
		System.out.println("total no of links:"+links.size());
		
		int numberOfBrokenLinks = 0;
		
		for(WebElement Element: links) {
			String hreAttFvalue = Element.getAttribute("href");
			
			if(hreAttFvalue == null ||hreAttFvalue.isEmpty() ) {
				System.out.println("href attribute value is null or emty. so not possible to check");
				continue;
			}
			try {
				
				URL linkurl = new URL(hreAttFvalue);				
				HttpURLConnection conn = (HttpURLConnection) linkurl.openConnection();
				conn.connect(); 
		
				
				if(conn.getResponseCode()>400) {
					System.out.println(hreAttFvalue+"============> broken link");
					numberOfBrokenLinks++;
					
				}
		 		else {
					System.out.println(hreAttFvalue+"=============> not a broken link");
				}
			}
			catch(Exception e){
				
			}
			
		}
		System.out.println("Number of links:"+numberOfBrokenLinks);

	}

}
