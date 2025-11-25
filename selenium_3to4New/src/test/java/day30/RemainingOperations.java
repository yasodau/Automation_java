package day30;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RemainingOperations {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		
		WebElement btnlogin = driver.findElement(By.name("login"));
		
		boolean displayed = btnlogin.isDisplayed();
		System.out.println(displayed);
		
		boolean enabled = btnlogin.isEnabled();
		System.out.println(enabled);
		
		WebElement createBtn = driver.findElement(By.xpath("(//a[@role='button'])[2]"));
		createBtn.click();
		WebElement rdGender = driver.findElement(By.xpath("(//input[@type='radio])[2]"));
		rdGender.click();
		
		boolean selected2 = rdGender.isSelected();
		System.out.println(selected2);
	}

}
