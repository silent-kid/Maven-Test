package test;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import page.LoginPage;
public class loginTestClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		LoginPage loginpage;
		
		driver = new ChromeDriver();
		loginpage = new LoginPage(driver);
		
		loginpage.naviagateTo();
		loginpage.login("invalid_user", "wrong");
		Thread.sleep(2000);
		loginpage.naviagateTo();
		loginpage.login("standard_user", "secret_sauce");
		Thread.sleep(2000);
		driver.quit();
	}

}
