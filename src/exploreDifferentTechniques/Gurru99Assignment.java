package exploreDifferentTechniques;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Gurru99Assignment {
	// p[text()='Top
	// Tutorials']/parent::div//span[@class='kt-blocks-info-box-title']
	WebDriver driver;

@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.guru99.com/");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}

	@Test
	public void Gurru99AssignmentTest() throws InterruptedException {
		System.out.println("Current URL: " + driver.getCurrentUrl());

		WebElement parentElement = driver.findElement(By.xpath("//p[text()='Top Tutorials']"));
		System.out.println(parentElement.getText());
		

		List<WebElement> childElements = driver.findElements(
				By.xpath("//p[text()='Top Tutorials']/parent::div//span[@class='kt-blocks-info-box-title']"));
		for (int i = 0; i < childElements.size(); i++) {
			

			//parentElement = driver.findElement(By.xpath("//p[text()='Top Tutorials']"));
			childElements = driver.findElements(
					By.xpath("//p[text()='Top Tutorials']/parent::div//span[@class='kt-blocks-info-box-title']"));
			WebElement element = childElements.get(i);
			System.out.println(element.getText());
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click()", element);
			System.out.println("Current URL: " + driver.getCurrentUrl());

			driver.navigate().back();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.presenceOfElementLocated(
			    By.xpath("//p[text()='Top Tutorials']")
			));

			}

		}

	


	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}
}
