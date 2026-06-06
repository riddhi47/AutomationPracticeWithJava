package seleniumJavaPractice.WebDriverDemoScripts;



import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.nio.file.Files;


public class BasicCommands {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		  
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		
		// Step 1: Launch browser
        driver.get("https://automationteststore.com");
		
      
		
	}

}
