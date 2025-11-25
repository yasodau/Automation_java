package own;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class cost_print_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		driver.findElement(By.xpath("//input[@name=\"q\"]")).sendKeys("mobiles under 20000",Keys.ENTER);
		List<WebElement> ele = driver.findElements(By.xpath("//div[@class=\"KzDlHZ\"]"));
		for(WebElement x:ele) {
			System.out.println(x.getText());
		}
	}

}
