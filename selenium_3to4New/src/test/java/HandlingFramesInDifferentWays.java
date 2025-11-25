import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingFramesInDifferentWays
{
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://ui.vision/demo/webtest/frames/");
//		WebElement frame = driver.findElement(By.xpath("//frame[@src=\"frame_1.html\"]"));
//		driver.switchTo().frame(frame);
//		driver.findElement(By.xpath("//input[@name=\"mytext1\"]")).sendKeys("yasoda");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	 wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//frame[@src=\"frame_1.html\"]")));
		driver.findElement(By.xpath("//input[@name=\"mytext1\"]")).sendKeys("yasoda");
	}
}
