package Testing_salinuim;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;


public class sampletesting {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("Hello and welcome   ");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
			driver.get("http://www.google.com");
			Thread.sleep(1500);
			String pagetitle = driver.getTitle();
			System.out.println(pagetitle);
			WebElement search= driver.findElement(By.name("q"));
			search.sendKeys("India");
			search.sendKeys(Keys.ENTER);
			String actualurl = driver.getCurrentUrl();
			System.out.println(actualurl);
			
			
			//driver.findElement(By.name("login-button")).click();
			//driver.quit();

	}

}
