package seleniumJavaPractice.WebDriverDemoScripts;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserNavigationCommands {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Step 1: Launch browser
		WebDriver driver = new ChromeDriver();
		  
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		
		// Step 2: Navigate to website using get()
        driver.get("https://automationteststore.com");
        
        // Step 3: Navigate to another page using to()
        driver.navigate().to("https://automationteststore.com/index.php?rt=product/category&path=68");
        
        // Step 4: Go back to previous page
        driver.navigate().back();
        
        // Step 5: Go forward
        driver.navigate().forward();
        
        // Step 6: Refresh the page
        driver.navigate().refresh();      
	}
}
