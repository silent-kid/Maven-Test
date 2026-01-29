package Testing_salinuim;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class hovertest {

    public static void main(String[] args) throws InterruptedException {
        // Setup WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open Google homepage
        driver.get("http://www.google.com");

        // Wait until the search box is visible (optional)
        WebElement search = driver.findElement(By.name("q"));

        // Create Actions object to simulate complex actions
        Actions a = new Actions(driver);

        // Find the Google Lens icon (id="lensSearchButton")
        WebElement lensIcon = driver.findElement(By.id("lensSearchButton"));

        // Hover over the Google Lens icon (move the mouse to the element)
        a.moveToElement(lensIcon).perform();  // Perform the hover action

        // Wait for a while to see the hover effect (optional)
        Thread.sleep(5000);  // This will wait for 5 seconds

        // Close the browser after the action is completed
        driver.quit();
    }
}