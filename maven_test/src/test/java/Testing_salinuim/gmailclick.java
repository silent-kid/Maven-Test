package Testing_salinuim;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class gmailclick {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("Hello and welcome   ");
		//WebDriver is an interface and ChromeDriver is a class
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("http://www.google.com");
		Thread.sleep(1500);
		String pagetitle = driver.getTitle();
		System.out.println(pagetitle);
		//driver.findElement(By.linkText("Gmail")).click();
		//driver.findElement(By.linkText("Sign in")).click();
		driver.findElement(By.xpath("//a[@class='gb_Z' and text()='Images']")).click();
		Thread.sleep(1500);
		driver.navigate().back();
		
		//userp.sendKeys(Keys.ENTER);
		//String actualurl = driver.getCurrentUrl();
		//System.out.println(actualurl);
			
	}

}
