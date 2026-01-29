package test;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import page.googlesearchpage;

public class googleTestClass_POM {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		googlesearch();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		Thread.sleep(5000);
		driver.quit();
	}
	public static void googlesearch() {
		driver = new ChromeDriver();
		driver.get("http://www.google.com");
		driver.manage().window().maximize();
		googlesearchpage.textbox_search(driver).sendKeys("India");
		googlesearchpage.textbox_search(driver).sendKeys(Keys.ENTER);
	}
}
