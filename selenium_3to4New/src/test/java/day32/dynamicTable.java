package day32;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamicTable {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practice.expandtesting.com/dynamic-table");
		 List<WebElement> rows = driver.findElements(By.xpath("//table[@class=\"table table-striped\"]/tbody/tr"));
		 System.out.println(rows.size());
		 
		 for(int r = 1;r<=rows.size();r++) {
			 WebElement names = driver.findElement(By.xpath("//table[@class=\"table table-striped\"]/tbody/tr["+ r +"]/td[1]"));
			 System.out.println(names.getText());
			 if(names.getText().equals("Chrome")) {
				 String cpuLoad = driver.findElement(By.xpath(" //td[normalize-space()='Chrome' ]//following-sibling::*[contains(text(),'%')]")).getText();
				 //td[text()='Chrome' ]//following-sibling::*[contains(text(),'%')]
				 
				 String value = driver.findElement(By.xpath("//p[@id=\"chrome-cpu\"]")).getText();
				 
				 System.out.println("the Cpu load from the table : "+cpuLoad);
				 System.out.println("the Cpu Load from the Highlight : "+value);
				 
				 if(value.contains(cpuLoad)) {
					 System.out.println("cpu load of chrome is equal");
				 }
				 else {
					 System.out.println("cpu load is not equal");
				 }
				 
			 }
			 
		 }

	}

}
