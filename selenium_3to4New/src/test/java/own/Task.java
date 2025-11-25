package own;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class Task {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.google.com");
		 List<WebElement> lists = driver.findElements(By.tagName("a"));
		 System.out.println("No.of links: "+lists.size());
		 for(WebElement x:lists) {
			 String text = x.getText().trim();
			 boolean isDisplayed = x.isDisplayed();
			 
			 if(isDisplayed) {
				 System.out.println("visible linke tesxt:"+text);
			 }
			 else {
				 System.out.println("non visible link text:"+text);
			 }
			 
		 }
		
		Thread.sleep(3000);
		 
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://ui.vision/demo/webtest/frames");
		
	    driver.switchTo().frame(3);	
	    WebElement img = driver.findElement(By.xpath("//input[@name=\'mytext4\']"));	
	    img.sendKeys("krishna");
		File src = img.getScreenshotAs(OutputType.FILE);
		File dest = new File("C:\\Users\\kittu\\OneDrive\\Desktop\\screenshot\\krishna2.png");
		Files.copy(src, dest);
	   	driver.switchTo().defaultContent();   	
	   	Thread.sleep(3000);
	   
	   	driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.w3schools.com/HTML/html5_draganddrop.asp");
		WebElement drag = driver.findElement(By.xpath("(//img[@id=\'img1\'])[1]"));
		WebElement drop = driver.findElement(By.xpath("(//div[@id=\'div2\'])[1]"));	
		Actions ac = new Actions(driver);	
		ac.dragAndDrop(drag, drop).perform();
		
	 	driver.switchTo().newWindow(WindowType.TAB);
	  	driver.get("https://text-compare.com");
	    driver.findElement(By.xpath("//textarea[@id=\"inputText1\"]")).sendKeys("yasoda");
	    ac.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
	    ac.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
	    ac.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
	    ac.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
		
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com");
	   	driver.findElement(By.xpath("(//a[@role=\'button\'])[2]")).click();
	   	driver.findElement(By.xpath("//input[@name=\'firstname\']")).sendKeys("Yasoda Krishna",Keys.TAB,"Uppuganti");
	   	WebElement day = driver.findElement(By.xpath("//select[@aria-label=\'Day\']"));
	   	Select d = new Select(day);
	   	d.selectByIndex(24);
	   	WebElement month = driver.findElement(By.xpath("//select[@aria-label=\'Month\']"));
	   	Select m = new Select(month);
	   	m.selectByContainsVisibleText("Mar");
	   	WebElement year = driver.findElement(By.xpath("//select[@aria-label=\'Year\']"));
	   	Select y = new Select(year);
	   	y.selectByContainsVisibleText("2001");
	   	
	   	driver.findElement(By.xpath("(//input[@id=\'sex\'])[2]")).click();
	   	driver.findElement(By.xpath("(//input[@class=\'inputtext _58mg _5dba _2ph-\'])[5]")).sendKeys("yasoda@gmail.com",Keys.TAB,"Deaon9@");
 
	   	WebElement img1 = driver.findElement(By.xpath("//button[@name=\'websubmit\']"));
	   	File src1 = img1.getScreenshotAs(OutputType.FILE);
	   	File drp2 = new File("C:\\Users\\kittu\\OneDrive\\Desktop\\screenshot\\krishna5.png");
	   	Files.copy(src1, drp2);
	   		
	}
}
