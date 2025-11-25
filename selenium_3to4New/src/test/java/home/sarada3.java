package home;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class sarada3 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.redbus.in/");
		driver.findElement(By.xpath("//i[@class=\"icon___0039d4 icon icon-date_range\"]")).click();
		driver.findElement(By.xpath("(//i[@role=\"button\"])[2]")).click();
		List<WebElement> dates = driver.findElements(By.xpath("//ul[@class=\"datesWrap___add8bb\"]//following-sibling::li[1]"));
		for(WebElement date:dates) {
			String text = date.getText();
		
			
		}
		
		
		
	}

}
