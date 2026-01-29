package Testing_salinuim;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_drop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.navigate().to("http://demo.guru99.com/test/drag_drop.html");
		
		Actions a = new Actions(driver); 
		WebElement From = driver.findElement(By.xpath("//*[@id='credit2']/a"));
        WebElement To = driver.findElement(By.xpath("//*[@id='bank']/li"));
        
        a.dragAndDrop(From, To).build().perform();
        Thread.sleep(5000);
        driver.quit();

	}

}
