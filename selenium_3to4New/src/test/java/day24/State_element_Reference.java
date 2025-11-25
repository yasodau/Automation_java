package day24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class State_element_Reference {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com");
		WebElement textarea = driver.findElement(By.id("ta1"));
		textarea.sendKeys("yasoda");
		driver.findElement(By.linkText("compendiumdev")).click();
		driver.navigate().back();
		textarea = driver.findElement(By.id("ta1"));
		textarea.clear();
		

	}

}
