package exploreDifferentTechniques;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

public class AlertAssignmentguru99 {
	WebDriver driver;

	@BeforeMethod
		public void setUp() {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demo.guru99.com/V4/");
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	@Test
	public void AlertAssignmentguru99Test() throws InterruptedException {
		driver.findElement(By.xpath("//input[@name='uid']")).sendKeys("mngr650570");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("ajArUmA");
		driver.findElement(By.xpath("//input[@value='LOGIN']")).click();
		driver.findElement(By.xpath("//a[text()='Delete Customer']")).click();
		driver.findElement(By.xpath("//input[@name='cusid']")).sendKeys("123");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		//String textonAlert=driver.switchTo().alert().getText();
		Alert al=driver.switchTo().alert();
		Assert.assertEquals("Do you really want to delete this Customer?", al.getText());
		al.accept();
		Thread.sleep(2000);
		String textonAlert2=driver.switchTo().alert().getText();
		Assert.assertEquals(textonAlert2, "Customer does not exist!!");
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
	}
	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}
}
