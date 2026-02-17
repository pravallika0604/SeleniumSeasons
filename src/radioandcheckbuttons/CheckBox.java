package radioandcheckbuttons;

import java.awt.AWTException;
import java.awt.Robot;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



public class CheckBox {
	WebDriver driver;
	@BeforeMethod
	public void setUp() throws InterruptedException {
		driver =new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms09.htm");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	@Test
	public void  checkBoxTest1() throws InterruptedException, AWTException {
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		new Robot();
		
	}
	
	
	@Test
	public void  CheckBoxTest2() throws InterruptedException {
		
		//List<WebElement> allchecks=driver.findElements(By.xpath("//input[@type='checkbox']/parent::td[@class='table5']"));
				//input[@type='checkbox']/parent::td[@class='table5']
				//✔️ This XPath is valid
				//✔️ Selenium finds the <td> element
				//✔️ So it highlights correctly in the browser
				/*
				 * <td> → container
				 *  <input type="checkbox"> 
				 *  → actual checkbox Important Selenium rule isSelected() works only on: 
				 *  <input type="checkbox"> 
				 *  <input type="radio">
				 * <option>
				 *  🚫 It does not work on:
				 *   <td> 
				 *   <div>
				 *    <span>
				 */
				
				
				
		List<WebElement> allchecks=driver.findElements(By.xpath("//td[@class='table5']/input[@type='checkbox']"));
		for (WebElement check : allchecks) {
			if(check.isSelected()) {
				((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", check);
				Thread.sleep(1000);
			}
			
			
		}
		Thread.sleep(1000);
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
	}
	
	@Test
	public void  CheckBoxTest3() throws InterruptedException {
		
		List<WebElement> allchecks=driver.findElements(By.xpath("//td[@class='table5']/input[@type='checkbox']"));
		for (WebElement check : allchecks) {
			if(!check.isSelected()) {
				((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", check);
				Thread.sleep(1000);
			}
			
		}
		Thread.sleep(1000);
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
	}
	@AfterMethod
	public void teardown() throws InterruptedException {
		driver.quit();
		Thread.sleep(1000);
	}
}
