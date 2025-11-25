package day24;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class No_Such_Element_Exception{
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com");
		// first reason to get the no such element exception if the path of the element is wrong
		//driver.findElement(By.id("serch1")).sendKeys("yasoda");   // here the id value is wrong so the scrip throws the no such element exception
		
		
	//Second reason to get the no such element exception is if the element have take some time to visible	
		driver.findElement(By.className("dropbtn")).click();
		
	//	driver.findElement(By.linkText("Facebook")).click();   here we didnt give time to element to be visible so we need to use the WebDriverWit
		
		WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement click = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Facebook")));
		click.click();
		
	//third reasons is if the element is in the frame we need to switch to frame otherwise we will get the no succh element exception
		
	 driver.switchTo().newWindow(WindowType.TAB);
	 driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_form_submit");
	 driver.switchTo().frame("iframeReault");
	 driver.findElement(By.xpath("//input[id='fname']")).sendKeys("krishna");
	 
		
	}
}
