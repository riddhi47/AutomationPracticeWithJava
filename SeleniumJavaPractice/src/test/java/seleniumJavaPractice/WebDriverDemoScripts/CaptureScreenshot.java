package seleniumJavaPractice.WebDriverDemoScripts;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		// Step 1: Launch browser
		WebDriver driver = new ChromeDriver();
		  
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		
		
        driver.get("https://automationteststore.com");
		
        // Step 2: Typecast to TakesScreenshot
        TakesScreenshot ts = (TakesScreenshot)driver;
        
        // Step 3: Capture screenshot
        File srcFile = ts.getScreenshotAs(OutputType.FILE);
        
        // Step 4: Destination path (using system property instead of hardcoded path)
		String path = System.getProperty("user.dir")+"/screenshots/Homepage.jpeg";
		File destFile = new File(path);
		
		// Step 5: Copy file
		Files.copy(srcFile.toPath(), destFile.toPath());
		
	}

}
