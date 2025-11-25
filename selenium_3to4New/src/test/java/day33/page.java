package day33;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public interface page {
	void login();
	
}

class Login implements page{

	@Override
	public void login() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");	
	}
	
	public static void main(String[] args) {
		Login l = new Login();
		l.login();
	}
	
}
