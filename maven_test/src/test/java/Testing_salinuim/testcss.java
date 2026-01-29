package Testing_salinuim;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class testcss {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.out.println("Hello and welcome");

        WebDriver driver = new ChromeDriver();
        
        driver.manage().window().maximize();
        driver.get("https://saucedemo.com/");
        
     // Using CSS Selectors with Classes
        WebElement usern = driver.findElement(By.cssSelector("input.input_error#user-name"));
        usern.sendKeys("standard_user");

        WebElement userp = driver.findElement(By.cssSelector("input.input_error#password"));
        userp.sendKeys("secret_sauce");

        // Using class to select the login button
        driver.findElement(By.cssSelector("input.btn_action#login-button")).click();

        
        Thread.sleep(5000);
        driver.quit();
	}

}
