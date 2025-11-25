package day17;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBoxes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com");
		
		List<WebElement> element = driver.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));
		
		
 // 1 way to click the all check boxes
		for(int i = 0;i<=element.size();i++) {
			element.get(i).click();
		} 
		
		
		
	/* 2 nd way to click the all check boxes	
		for(WebElement x:element) {
			x.click();
		} */
		
		
		
		// i just want to click the last 3 check boxes    
		// total no of check boxe 7  -  check boxes we want to clicl 3  = 4		
	/*	for(int i = 4 ; i<= element.size();i++) {
			element.get(i).click();
		} */
		
		// i   want to unselect the check boxes which are already selected
	/*
		for (int i = 0;i<3;i++) {
			element.get(i).click();
		}
		
		Thread.sleep(3000);
		for(int i = 0;i<=element.size();i++) {
			if(element.get(i).isSelected()) {
				element.get(i).click();
			}
		}
			*/
		
		//i want to click the middle 3 check boxes
//		int click = 0;
//		
//		for(int i = 2;i<=5;i++) {
//			element.get(i).click();
//			
//			/*click++;
//			
//			if (click == 4) {
//				
//				break;
//			}*/
//			
//		}
		
		
			
	}

}
