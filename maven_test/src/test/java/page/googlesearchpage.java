package page;

import java.time.Duration;
import org.openqa.selenium.*;

public class googlesearchpage {
	
	private static WebElement element = null;
	public static WebElement textbox_search(WebDriver driver) {
		element = driver.findElement(By.name("q"));
		return element;
	}

}
