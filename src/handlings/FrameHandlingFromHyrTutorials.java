package handlings;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FrameHandlingFromHyrTutorials {
	WebDriver driver;
	@BeforeMethod
	public void setUp() throws InterruptedException {
		driver =new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html#");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}
	@Test
	public void  FrameHandlingTest() throws InterruptedException {
		driver.findElement(By.xpath("(//input[@id='name'])[1]")).sendKeys("Text1");
		
		
		driver.switchTo().frame("frm1");
		Select courseDD_dd1= new Select(driver.findElement(By.id("course")));
		courseDD_dd1.selectByVisibleText("Python");		
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//input[@id='name'])[1]")).clear();
		driver.findElement(By.xpath("(//input[@id='name'])[1]")).sendKeys("Text2");
		driver.switchTo().frame("frm2");
		Thread.sleep(3000);
		driver.findElement(By.id("firstName")).sendKeys("Pravi");
		Thread.sleep(3000);
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("(//input[@id='name'])[1]")).clear();
		driver.findElement(By.xpath("(//input[@id='name'])[1]")).sendKeys("Text3");
		
		Thread.sleep(3000);
	}
	
	@AfterMethod
	public void teardown() throws InterruptedException {
		driver.quit();
		Thread.sleep(0);
	}

}
