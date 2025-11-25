package day10;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class fullScreenShots {
	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		
		  driver.get("https://www.google.com");
		  
		  
		  TakesScreenshot ts =  (TakesScreenshot) driver; 
		  
		  File src  = ts.getScreenshotAs(OutputType.FILE);
		  
		  File dest = new File( "C:\\Users\\kittu\\OneDrive\\Desktop\\screenshot\\krishna.png");
		  Files.copy(src, dest);
		  		  

		  
	}
}
