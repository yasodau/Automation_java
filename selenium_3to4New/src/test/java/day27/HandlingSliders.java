package day27;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingSliders {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://jqueryui.com/slider/#colorpicker");
		driver.switchTo().frame(0);
		
		WebElement red = driver.findElement(By.xpath("//div[@id=\'red\']"));
		WebElement green = driver.findElement(By.xpath("//div[@id=\"green\"]"));
		WebElement blue = driver.findElement(By.xpath("//div[@id=\"blue\"]"));
		
		Actions act  = new Actions(driver);
		act.dragAndDropBy(red, 33, 125)
		.dragAndDropBy(green, 90, 125)
		.dragAndDropBy(blue, 125, 125).perform();
		
		
	
	}

}
