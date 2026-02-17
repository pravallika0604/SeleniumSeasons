package waits;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HardWait {
	WebDriver driver;
	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
	}
	@Test
	public void HardWaitTest() throws InterruptedException {
		//org.openqa.selenium.NoSuchElementException: no such element: Unable to locate element: {"method":"xpath","selector":"//p[text()='Forgot your password? ']"}
		// so adding hard wait
		Thread.sleep(2000);
	driver.findElement(By.xpath("//p[text()='Forgot your password? ']")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//input[@name='username']")).sendKeys("abc");
	}
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
