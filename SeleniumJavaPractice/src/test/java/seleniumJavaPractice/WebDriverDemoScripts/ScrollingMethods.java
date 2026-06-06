package seleniumJavaPractice.WebDriverDemoScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollingMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://automationteststore.com/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//Method 1: Scroll Down by Fixed Pixels
		js.executeScript("window.scrollBy(0,1000)");
		
		Thread.sleep(2000);
		//Method 2: Scroll to Bottom of Page:
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		
		Thread.sleep(2000);
		//Method 3: Scroll to Top of Page
		js.executeScript("window.scrollTo(0,0)");
		
		Thread.sleep(2000);
		//Method 4: Scroll Until an Element is Visible
		WebElement specialsSection = driver.findElement(By.xpath("//h1//span[contains(text(),'See Products On Sale')]"));
		js.executeScript("arguments[0].scrollIntoView(true)",specialsSection);
		
		Thread.sleep(2000);
		//Method 5: Scroll Element to Center of Screen
		WebElement element = driver.findElement(By.xpath("//h1//span[contains(text(),'Latest Products')]"));
		js.executeScript("arguments[0].scrollIntoView({block:'center'})",element);
		
		Thread.sleep(2000);
		//Method 6: Selenium 4 Actions Class Scroll
		Actions actions = new Actions(driver);
		actions.scrollByAmount(0,1000).perform();
		
		driver.quit();
	}

}
