package miscellenousactions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RightClick {
	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
	}

	@Test
	public void rightClickTest() throws InterruptedException {
		Actions action = new Actions(driver);

		Thread.sleep(2000);
		/*
		 * action.contextClick(driver.findElement(By.
		 * xpath("//span[text()='right click me']"))) .pause(2000)
		 * .moveToElement(driver.findElement(By.xpath("//span[text()='Copy']"))).click()
		 * .build() .perform();
		 */

		action.contextClick(driver.findElement(By.xpath("//span[text()='right click me']")))
//tried to use keyUp but it wasnt worked
				/*
				 * .pause(2000).keyDown(Keys.DOWN) .pause(2000).keyDown(Keys.DOWN)
				 * .pause(2000).keyUp(Keys.UP)
				 */
		.pause(1000)
// from chatgpt
				/*
				 * // Move DOWN to 'Edit' .sendKeys(Keys.DOWN) .pause(500)
				 * 
				 * // Move DOWN to 'Cut' .sendKeys(Keys.DOWN) .pause(500)
				 * 
				 * // Move UP back to 'Edit' .sendKeys(Keys.UP) .pause(500)
				 * 
				 * // Click 'Edit' .sendKeys(Keys.ENTER)
				 */
	     

		
		
		  .keyDown(Keys.DOWN) .pause(2000) .keyDown(Keys.DOWN) .pause(2000)
		  .keyDown(Keys.DOWN) .pause(2000).keyDown(Keys.ENTER)
			.pause(2000).build().perform();
		Thread.sleep(2000);
		 

		

	}

	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(2000);
		driver.quit();
	}
}
