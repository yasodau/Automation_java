package day28;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DisableAutomatedMessage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("excludeSwitches", new String []{"enable-automation"});
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.facebook.com");
		@Nullable
		String title = driver.getTitle();
		System.out.println(title);
		

	}

}
