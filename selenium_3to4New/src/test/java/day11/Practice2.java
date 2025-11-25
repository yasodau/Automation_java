package day11;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		 
		Thread.sleep(2000);
		
		driver.switchTo().frame(0);
		
		driver.findElement(By.xpath("//input[@name=\'mytext1\']")).sendKeys("Krishna");
		
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame(1);
		driver.findElement(By.xpath("//input[@name=\'mytext2\']")).sendKeys("krisha");
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame(3);
		driver.findElement(By.xpath("//input[@name=\'mytext4\']")).sendKeys("krisha");
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame(4);
		driver.findElement(By.xpath("//input[@name=\'mytext5\']")).sendKeys("krisha");
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame(2);
		
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("krishna");
		driver.switchTo().defaultContent();
			 

	}

}
