package Testing_salinuim;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class waitTest {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.navigate().to("https://demoqa.com/dynamic-properties");
		//implicit wait
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		//System.out.println(driver.findElement(By.id("visibleAfter")).getText());
		//explicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        // Wait until the element is visible
        WebElement visibleAfterElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("visibleAfter")));
        System.out.println(visibleAfterElement.getText());
        driver.quit();
	}

}
