package Testing_salinuim;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Drop_down {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("http://demo.guru99.com/test/newtours/register.php");
		
		// Locate the Country dropdown
        WebElement countryDropdown = driver.findElement(By.name("country"));  // Locate by the 'name' attribute of the dropdown

        // Create a Select object for the dropdown
        Select countrySelect = new Select(countryDropdown);
        countrySelect.selectByValue("UNITED STATES");
        Thread.sleep(2000);  // Wait to see the selection

        // 2. Select by Index (index starts from 0)
        countrySelect.selectByIndex(5);  // Assuming index 5 exists
        Thread.sleep(2000);
        countrySelect.selectByVisibleText("CANADA");
        

        // Close the browser
     // 1. Check if the dropdown is enabled
        if (countryDropdown.isEnabled()) {
            System.out.println("Dropdown is enabled.");
        } else {
            System.out.println("Dropdown is disabled.");
        }
        System.out.println("Is Displayed "+countryDropdown.isDisplayed());
        
        
        WebElement selectedOption = countrySelect.getFirstSelectedOption();
        if (selectedOption.isSelected()) {
            System.out.println("The option '" + selectedOption.getText() + "' is selected.");
        } else {
            System.out.println("The option '" + selectedOption.getText() + "' is not selected.");
        }
        Thread.sleep(5000);
        driver.quit();
	}

}
