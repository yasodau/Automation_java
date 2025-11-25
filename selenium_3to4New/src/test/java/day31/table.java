package day31;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class table {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		WebElement table = driver.findElement(By.xpath("//table"));
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		System.out.println("total rows:"+rows.size());
		
		
		for(int i=0;i<rows.size();i++) {
		List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
		for(int j=0;j<cols.size();j++) {
			System.out.print(cols.get(j).getText()+" ");
		}

		System.out.println();
		}
		
		
		for (int i =1;i<rows.size();i++) {
			String name= rows.get(i).findElements(By.tagName("td")).get(0).getText();
			System.out.println(name);
		}
		
		
		for(int i=1;i<rows.size();i++) {
		List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
		if(cols.get(0).getText().equalsIgnoreCase("Praveen")) {
			System.out.println("Praveen age is:"+cols.get(1).getText());
		}
		}
		
		//coloms count
		List<WebElement> headers = rows.get(0).findElements(By.tagName("th"));
		System.out.println("total colmuns:"+headers.size());
		}

}