package radioandcheckbuttons;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import graphql.Assert;

public class RadioButton {
	WebDriver driver;
	@BeforeMethod
	public void setUp() throws InterruptedException {
		driver =new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms10.htm");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	@Test
	public void  RadioButtonTest1() throws InterruptedException {
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		
		
	}
	@Test
	public void  RadioButtonTest2() throws InterruptedException {
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Water']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Beer']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Wine']")).isSelected());
		
		
	}
	@Test
	public void  RadioButtonTest3() throws InterruptedException {
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("//input[@value='Milk']")));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", driver.findElement(By.xpath("//input[@value='Milk']")));
		//driver.findElement(By.xpath("//input[@value='Milk']")).click();
		Thread.sleep(2000);
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		
		
		
	}

	/*
	 * @Test public void RadioButtonTest4() throws InterruptedException {
	 * Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).
	 * isSelected());
	 * Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).
	 * isSelected());
	 * Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).
	 * isSelected());
	 * 
	 * 
	 * }
	 */
	@Test
	public void  RadioButtonTest5() throws InterruptedException {
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("//input[@value='Cheese']")));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", driver.findElement(By.xpath("//input[@value='Cheese']")));
		//driver.findElement(By.xpath("//input[@value='Cheese']")).click();
		Thread.sleep(2000);
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		
		
		
	}
	
	
	@AfterMethod
	public void teardown() throws InterruptedException {
		driver.quit();
		Thread.sleep(0);
	}
}
