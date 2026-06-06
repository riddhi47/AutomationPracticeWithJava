package seleniumJavaPractice.TestNGDemos;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNG_Annotation_Demo {

	WebDriver driver;
	WebDriverWait wait;
	int totalTests=0, passedTests=0;
	String reportPath = System.getProperty("user.dir")+"/SimpleReport.txt";
	
	// ========================= COMMON UTILITY METHOD =========================
	public void writeToReport(String message)
	{
		try {
			FileWriter writer = new FileWriter(reportPath,true);
			writer.write(message +"\n");
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	 // ========================= BEFORE SUITE =========================
	@BeforeSuite
	public void beforeSuite() throws IOException
	{
		//Create report file fresh
		File report = new File(reportPath);
		if(report.exists())
		{
			report.delete();
		}
		report.createNewFile();
		writeToReport("=== TEST EXECUTION STARTED ===");
		
		 // Create screenshots folder
		File folder = new File(System.getProperty("user.dir")+"/screenshots");
		if(!folder.exists())
			folder.mkdir();
		System.out.println("BeforeSuite: Global setup done");
	}
	
	// ========================= BEFORE TEST =========================
	@BeforeTest
	public void setupBrowser()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		System.out.println("BeforeTest: Browser launched");
	}
	
	// ========================= BEFORE CLASS =========================
	@BeforeClass
	public void openApplication()
	{
		driver.get("https://automationteststore.com/");
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		System.out.println("BeforeClass: Application opened");
	}
	
	// ========================= BEFORE METHOD =========================
	@BeforeMethod
	public void login()
	{
		driver.findElement(By.linkText("Login or register")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginFrm_loginname"))).sendKeys("Test123321000");
		driver.findElement(By.id("loginFrm_password")).sendKeys("Test105*");
		driver.findElement(By.cssSelector("button[title='Login']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@class='heading2']/span[text()='My Account']"))).isDisplayed(), "Login Failed");
		System.out.println("BeforeMethod: Login successful");
	}
	
	// ========================= TEST =========================
	@Test
	public void purchaseProductTest()
	{
		totalTests++;
		driver.findElement(By.xpath("//ul[@class='nav-pills categorymenu']//a[contains(@href,'path=68') and contains(normalize-space(),'Apparel & accessories')]")).click();
        driver.findElement(By.linkText("T-shirts")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".productcart"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='cart' and contains(normalize-space(),'Add to Cart')]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("cart_checkout1"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout_btn"))).click();

        WebElement continueBtn = wait.until(
        	    ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@title='Continue' and contains(@class,'btn-default')]"))
        	);

        	Assert.assertTrue(continueBtn.isDisplayed(), "Order not successful");

        passedTests++;
        writeToReport("Test Passed: Order placed successfully");
        System.out.println("Test: Product purchased successfully");
	}
	
	// ========================= AFTER METHOD =========================
	@AfterMethod
	public void logout()
	{
		Actions act = new Actions(driver);
		WebElement account = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@id='main_menu_top']//li[@data-id='menu_account']/a")));
		act.moveToElement(account).perform();
		WebElement logoutbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ul[@id='main_menu_top']//li[@data-id='menu_logout']/a")));
		logoutbtn.click();
        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Login or register"))).isDisplayed(),
                "Logout Failed"
        );
        System.out.println("AfterMethod: Logout successful");
	}
	
	// ========================= AFTER CLASS =========================
	@AfterClass
	public void closeBrowser()
	{
		driver.quit();
        System.out.println("AfterClass: Browser closed");
	}
	
	 // ========================= AFTER TEST =========================
	@AfterTest
	public void afterTest()
	{
		 	writeToReport("\n=== TEST SUMMARY ===");
	        writeToReport("Total Tests: " + totalTests);
	        writeToReport("Passed Tests: " + passedTests);
	        writeToReport("Failed Tests: " + (totalTests - passedTests));
	        System.out.println("AfterTest: Summary written");
	}
	
	// ========================= AFTER SUITE =========================
	@AfterSuite
	public void afterSuite()
	{
		writeToReport("\n=== TEST EXECUTION COMPLETED ===");
        System.out.println("AfterSuite: Final cleanup done");
	}
}
