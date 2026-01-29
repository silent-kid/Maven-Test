package Testing_salinuim;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigate_methods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("http://www.google.com");
		Thread.sleep(1500);
		String pagetitle = driver.getTitle();
		System.out.println(pagetitle);
		//driver.findElement(By.linkText("Gmail")).click();
		//driver.findElement(By.linkText("Sign in")).click();
		driver.findElement(By.xpath("//a[@class='gb_Z' and text()='Images']")).click();
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		driver.navigate().refresh();
		

	}

}
