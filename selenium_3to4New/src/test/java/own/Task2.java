package own;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Task2 {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.goibibo.com");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//span[@class=\"logSprite icClose\"]")).click();
		
		WebElement TextBox1 = driver.findElement(By.xpath("(//div[@class=\"sc-12foipm-2 eTBlJr fswFld \"])[1]"));
		Actions act = new Actions(driver);
		act.moveToElement(TextBox1).click().perform();
		act.sendKeys("DEL").perform();
		Thread.sleep(2000);
	    act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
	    act.click().perform();    
	    act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();

	    act.sendKeys("HYD").perform();
	    driver.findElement(By.xpath("(//div[@class=\"sc-12foipm-32 jVTqNw\"])[1]")).click();
	    driver.findElement(By.xpath("(//div[@class=\"sc-12foipm-2 eTBlJr fswFld \"])[3]")).click();
	    
	    driver.findElement(By.xpath("//p[@class=\"sc-jlwm9r-1 ewETUe\"]")).click();
	    driver.findElement(By.xpath("//div[@aria-label=\"Sun Jul 13 2025\"]")).click();
	     driver.findElement(By.xpath("(//div[@class=\"sc-12foipm-2 eTBlJr fswFld \"])[5]")).click();
	     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	     wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[@class=\"sc-12foipm-51 kZvHQU\"])[2]"))).click();
	     driver.findElement(By.xpath("(//span[@class=\"sc-12foipm-51 kZvHQU\"])[4]")).click();
	     
	     
	     driver.findElement(By.xpath("//span[@class=\"sc-12foipm-72 ezNmSh\"]")).click();
	     driver.findElement(By.xpath("//span[@class=\"button buttonPrimary pushRight widthFitContent\"]")).click();
	     driver.findElement(By.xpath("(//div[@class=\"appendBottom12 filterTimeSlots \"])[2]")).click();
	     driver.findElement(By.xpath("(//input[@id=\"listingFilterCheckbox\"])[3]")).click();
	     driver.findElement(By.xpath("(//input[@id=\"listingFilterCheckbox\"])[4]")).click();
	     driver.findElement(By.xpath("(//button[@class=\"ViewFareBtn  text-uppercase  clusterBtn\"])[1]")).click();
	     driver.findElement(By.xpath("(//button[@class=\"lato-black button buttonPrimary buttonBig fontSize14\"])[1]")).click();
	}
}

