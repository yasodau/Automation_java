package home;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GoogleAutomation {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in");
		String mainWindow = driver.getWindowHandle();
		driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("laptops",Keys.ENTER);
		
		List<WebElement> laptopNames = driver.findElements(By.xpath("//h2[@class=\"a-size-medium a-spacing-none a-color-base a-text-normal\"]"));
		List<WebElement> laptopPrices = driver.findElements(By.xpath("//span[@class=\"a-price-whole\"]"));
		for(WebElement laptopname:laptopNames) {
			String laptopText = laptopname.getText();
			System.out.println("name of the laptop : "+laptopText);
		}
		for(WebElement laptopPrice:laptopPrices) {
			String priceText = laptopPrice.getText();
			System.out.println("price of the laptop : "+priceText);
		}
		WebElement sort = driver.findElement(By.xpath("//span[@class=\"a-dropdown-prompt\"]"));	
		sort.click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement lowToHigh = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id=\"s-result-sort-select_1\"]")));
		lowToHigh.click();
		
		WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@data-cy=\"title-recipe\"])[3]")));
		product.click();
		
		
		   Set<String> noOfWindows = driver.getWindowHandles();
		   
		   for(String window:noOfWindows) {
			   if(!window.equals(mainWindow)) {
				   driver.switchTo().window(window);
			   }
		   }
		
		WebElement productName = driver.findElement(By.xpath("//span[@id=\"productTitle\"]"));
		System.out.println("product name : "+productName.getText());
		
		WebElement productPrice = driver.findElement(By.xpath("(//span[@class=\"a-price-whole\"])[1]"));
		System.out.println("product price : "+productPrice.getText() );
		
		WebElement cart = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id=\"add-to-cart-button\"]")));
		cart.click();
		
		@Nullable
		String currentTabTitle = driver.getTitle();
		System.out.println(currentTabTitle);
		
		
		
		
	}

}
