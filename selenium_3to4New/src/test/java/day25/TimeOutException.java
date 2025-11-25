package day25;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TimeOutException {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//  But We can set time limit for the web page to load using pageLoad
driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(2));
		driver.get("https://omayo.blogspot.com");
	}
}
