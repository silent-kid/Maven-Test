package Testing_salinuim;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/nested_frames");
        
        driver.switchTo().frame("frame-bottom");
        WebElement l = driver.findElement(By.cssSelector("body"));
        
        driver.switchTo().parentFrame();
        
        driver.switchTo().frame("frame-top");
        
        WebElement l1 = driver.findElement(By.id("content"));
        System.out.println(l1.getText());
        System.out.println(driver.findElements(By.tagName("frame")).size());
        driver.quit();

	}

}
