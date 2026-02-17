package handlings;

import org.openqa.selenium.By;

import java.util.Iterator;
import java.util.Set;
//import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class multipleWindowHandle2 {
	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://adactinhotelapp.com/");
	}

	@Test
	public void multipleWindowHandleTest() throws InterruptedException {
		String homePageId = driver.getWindowHandle();
		driver.findElement(By.xpath("//img[contains(@src,'google-play')]")).click();
		Set<String> allWindowHandles = driver.getWindowHandles();
		Iterator<String> it = allWindowHandles.iterator();
		while (it.hasNext()) {
			driver.switchTo().window(it.next());
			if (driver.getTitle().equals("Not Found")) {
				break;
			}
		}
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("selenium");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		Thread.sleep(3000);
		driver.switchTo().window(homePageId);
		Thread.sleep(3000);

		driver.findElement(By.xpath("//img[contains(@src,'ios-button')]")).click();
		allWindowHandles = driver.getWindowHandles();
		for (String windowHandle : allWindowHandles) {
			driver.switchTo().window(windowHandle);

			if (driver.getTitle().equals("TestFlight - Apple")) {
				break;
			}

			Thread.sleep(3000);
			driver.switchTo().window(homePageId);
			Thread.sleep(3000);

		}

	}

	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(2000);
		driver.quit();
	}
}
