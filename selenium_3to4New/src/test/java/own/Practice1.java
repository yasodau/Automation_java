package own;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class Practice1 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.google.com");
		
		List<WebElement> element = driver.findElements(By.tagName("a"));
		int size = element.size();
		System.out.println(size);
		
		for(WebElement x :element) {
			String text = x.getText().trim();
			
			System.out.println("no of links present in the page: "+text);
		}
		driver.get("https://ui.vision/demo/webtest/frames");
		
		
		WebElement element1 =driver.findElement(By.xpath("//iframe[@src='frame_4.html']"));
		driver.switchTo().frame(element1);
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("C:\\Users\\kittu\\OneDrive\\Desktop\\screenshot\\yasoda1.png");
		Files.copy(src, dest);
		
		
	}

}
