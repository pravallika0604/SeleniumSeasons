package handlings;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FrameHandling {
	WebDriver driver;
	@BeforeMethod
	public void setUp() throws InterruptedException {
		driver =new ChromeDriver();
		driver.get("https://www.angelfire.com/super/badwebs/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}
	@Test
	public void  FrameHandlingTest() throws InterruptedException {
		driver.switchTo().frame("main");
		driver.findElement(By.xpath("//b[contains(text(),\" example \" )]")).click();
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		driver.switchTo().frame("contents");
		driver.findElement(By.xpath("(//a[.//font[contains(text(),'Frames Page')]])[1]")).click();
		Thread.sleep(3000);
	}
	
	@AfterMethod
	public void teardown() throws InterruptedException {
		driver.quit();
		Thread.sleep(0);
	}

}
