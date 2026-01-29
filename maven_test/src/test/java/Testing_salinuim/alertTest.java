package Testing_salinuim;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class alertTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.navigate().to("https://demo.guru99.com/test/delete_customer.php");
		
		driver.findElement(By.name("cusid")).sendKeys("2512119");
		driver.findElement(By.name("submit")).submit();
		Thread.sleep(2000); 
        
        // Switch to the alert, get the alert message and accept the alert
        Alert alert = driver.switchTo().alert();
        
        // Get and print the alert message
        String alertMessage = alert.getText();
        System.out.println("Alert message: " + alertMessage);
        
        // Accept the alert (click "OK")
        //alert.accept();
        alert.dismiss();
        Thread.sleep(2000); 
        driver.quit();


	}

}
