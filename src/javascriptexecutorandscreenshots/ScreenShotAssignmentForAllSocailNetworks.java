package javascriptexecutorandscreenshots;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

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

public class ScreenShotAssignmentForAllSocailNetworks {

	WebDriver driver;

	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.irctc.co.in/nget/train-search");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}

	@Test
	public void ScreenShotAssignmentTest() throws InterruptedException, IOException {
		try {
			driver.findElement(By.xpath("//button[text()='OK']")).click();
		} catch (Exception e) {
			e.getMessage();
		}
		Thread.sleep(5000);
		String homePageId = driver.getWindowHandle();
		List<WebElement> elements = driver.findElements(By.xpath("//a[contains(@aria-label, 'I.R.C.T.C. Official')]"));
		for (int i = 0; i < elements.size(); i++) {

			String attributeValue = elements.get(i).getAttribute("alt");
                 JavascriptExecutor js = (JavascriptExecutor)driver;
			String fileName = attributeValue.replaceAll("[^a-zA-Z0-9]", "_");
			System.out.println("new attribute value: " + fileName);
			//You’re getting ElementClickInterceptedException, and this is exactly the right place to use JavascriptExecutor.
			//element click intercepted
			//Other element would receive the click: google_ads_iframe
			//elements.get(i).click();
			js.executeScript("arguments[0].scrollIntoView(true);", elements.get(i));
			js.executeScript("arguments[0].click();", elements.get(i));
	

			Thread.sleep(5000);

			for (String windowId : driver.getWindowHandles()) {
				if (!windowId.equals(homePageId)) {
					driver.switchTo().window(windowId);
					break;
				}
			}

			File srcFile1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(srcFile1, new File(System.getProperty("user.dir") + "/" + fileName + i + 5 + ".png"));
			driver.close();
			driver.switchTo().window(homePageId);
			elements = driver.findElements(By.xpath("//a[contains(@aria-label, 'I.R.C.T.C. Official')]"));
		}
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
