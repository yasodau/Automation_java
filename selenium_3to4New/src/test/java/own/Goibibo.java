package own; 
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Goibibo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.goibibo.com/");
		driver.findElement(By.xpath("//span[@class=\"logSprite icClose\"]")).click();
		
		WebElement element = driver.findElement(By.xpath("(//div[@class=\"sc-12foipm-2 eTBlJr fswFld \"])[1]"));
		Actions act = new Actions(driver);
		act.moveToElement(element).click().perform();
		act.sendKeys("HYD").perform();
		driver.findElement(By.xpath("(//div[@class=\"sc-12foipm-32 jVTqNw\"])[1]")).click();
		
		WebElement returnTrip = driver.findElement(By.xpath("(//div[@class=\"sc-12foipm-2 eTBlJr fswFld \"])[2]"));
		act.moveToElement(returnTrip).click().perform();
		act.sendKeys("BAN").perform();
		
		driver.findElement(By.xpath("(//div[@class=\"sc-12foipm-32 jVTqNw\"])[1]")).click();		
		driver.findElement(By.xpath("(//div[@class=\"sc-12foipm-2 eTBlJr fswFld \"])[3]")).click();		
		String ExpectedmonthYear,ExpectedDate,ExpectedReturnDate;
		ExpectedmonthYear = "September 2025";
		ExpectedDate = "20";
		ExpectedReturnDate = "27";
		while(true) {	
		String text = driver.findElement(By.xpath("(//div[@role=\"heading\"])[2]")).getText();	
		if(text.contains(ExpectedmonthYear)) {
			break;
		}
		else {
			driver.findElement(By.xpath("//span[@aria-label=\"Next Month\"]")).click();
		}
		}
		List<WebElement> day = driver.findElements(By.xpath("(//div[@class=\'DayPicker-Body\'])[2]//div[@class=\'DayPicker-Day\']"));
		for(WebElement x:day) {
			String CurrenTDate = x.getText();
			System.out.println(CurrenTDate);
			if(CurrenTDate.equals(ExpectedDate)) {
				JavascriptExecutor es = (JavascriptExecutor) driver;
				es.executeScript("arguments[0].click()",x);
				break;
			}
		}	
		WebElement returnTrip1 = driver.findElement(By.xpath("(//div[@class=\"sc-12foipm-2 eTBlJr fswFld \"])[4]"));
		act.doubleClick(returnTrip1).perform();
		
	}
}
