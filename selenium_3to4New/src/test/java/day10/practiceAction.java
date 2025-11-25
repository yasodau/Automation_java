package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class practiceAction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://text-compare.com/");
		
		driver.findElement(By.xpath("//textarea[@id=\'inputText1\']")).sendKeys("INDIA PLAYING AGAINST PAKISTAN");
		
		Actions act = new Actions(driver);
		
		act.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		act.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		act.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		act.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		act.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		act.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		act.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		act.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		act.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();

	}

}
