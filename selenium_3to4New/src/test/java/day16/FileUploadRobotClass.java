  package day16;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadRobotClass {

	public static void main(String[] args) throws InterruptedException, AWTException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com");
		driver.findElement(By.linkText("Register")).click();
		
		WebElement jse = driver.findElement(By.xpath("(//div[@class=\"focusable optionWrap  \"])[1]"));
	    jse.click();
	    Thread.sleep(2000);
	    		
		WebElement jse1 = driver.findElement(By.xpath("//button[@class=\"uploadResume resman-btn-primary resman-btn-small\"]"));
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].click()",jse1);
			 
		String path = "D:\\Yasoda-Krishna-Uppuganti-Resume.pdf";	
		Thread.sleep(2000);
		
		StringSelection selection = new StringSelection(path);
		
		Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard();
		
		clip.setContents(selection, null);
				
		Thread.sleep(2000);
				
		Robot r = new Robot();	
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);		
		Thread.sleep(2000);
		
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);	
		Thread.sleep(2000);	
		
		r.keyPress(KeyEvent.VK_ENTER);		
		r.keyRelease(KeyEvent.VK_ENTER);
		
		}

}
