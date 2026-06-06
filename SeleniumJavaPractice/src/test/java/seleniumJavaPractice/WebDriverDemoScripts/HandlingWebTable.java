package seleniumJavaPractice.WebDriverDemoScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingWebTable {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));

        for (WebElement row : rows) {

            List<WebElement> columns =
                    row.findElements(By.tagName("td"));

            for (WebElement column : columns) {

                System.out.print(column.getText() + " ");
            }

            System.out.println();
            
        }
	}

}
