package Testing_salinuim;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginTest {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("Hello and welcome   ");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://saucedemo.com/");
		Thread.sleep(1500);
		WebElement usern= driver.findElement(By.id("user-name"));
		usern.sendKeys("standard_user");
		WebElement userp= driver.findElement(By.id("password"));
		userp.sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}

}
