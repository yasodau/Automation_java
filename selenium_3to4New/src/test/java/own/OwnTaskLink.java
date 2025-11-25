package own;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class OwnTaskLink {

	public static void main(String[] args) throws AWTException, InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testpages.herokuapp.com/styled/basic-html-form-test.html");
		driver.findElement(By.name("username")).sendKeys("Yasoda Krishna");
		driver.findElement(By.name("password")).sendKeys("Deamon9@");
		driver.findElement(By.name("comments")).sendKeys("from Amalapuram");
		
		WebElement click = driver.findElement(By.name("filename"));
		JavascriptExecutor src= (JavascriptExecutor) driver;
		src.executeScript("arguments[0].click()", click);
		
		String path = "D:\\Yasoda-Krishna-Uppuganti-Resume.pdf"; 
		Thread.sleep(2000);
		StringSelection sc = new StringSelection(path);
		Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard();
		clip.setContents(sc, null);
		
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		Thread.sleep(1000);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		List<WebElement> checkbox = driver.findElements(By.xpath("//input[@type=\"checkbox\"][@name=\"checkboxes[]\"]"));
		for(int i =0;i<2;i++) {
			checkbox.get(i).click();
		}
		
		driver.findElement(By.name("radioval")).click();
		
		 WebElement dropdown = driver.findElement(By.xpath("//select[@name=\"dropdown\"]"));	 
		 Select s = new Select(dropdown);
		 s.selectByVisibleText("Drop Down Item 4");
		 
		 WebElement sliders = driver.findElement(By.xpath("//select[@multiple=\"multiple\"]"));
		 Select sl = new Select(sliders);
		 sl.selectByVisibleText("Selection Item 1");
		 sl.deselectByVisibleText("Selection Item 4");
		
	}

}
