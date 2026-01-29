package Testing_salinuim;

import org.openqa.selenium.*;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseSim {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("http://www.google.com");
		WebElement search= driver.findElement(By.name("q"));
		Actions a = new Actions(driver); 
		a.moveToElement(search).click();
		a.keyDown(Keys.SHIFT);//pressing the shift key
		a.sendKeys("india").keyUp(Keys.SHIFT).build().perform();//release the shift key
		a.contextClick(search).perform();//mouse right click on search bar
		WebElement hover = driver.findElement(By.id("lensSearchButton"));
		a.moveToElement(hover).build().perform();
		Thread.sleep(5000);
		driver.quit();
		
	}

}
