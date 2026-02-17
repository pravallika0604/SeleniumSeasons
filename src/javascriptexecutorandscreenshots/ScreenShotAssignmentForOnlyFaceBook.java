package javascriptexecutorandscreenshots;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ScreenShotAssignmentForOnlyFaceBook {
	
	WebDriver driver;
	@BeforeMethod
	public void setUP() throws InterruptedException {
		 driver =new ChromeDriver();
		driver.get("https://www.irctc.co.in/nget/train-search");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}
	@Test
	public void ScreenShotAssignmentTest() throws InterruptedException, IOException {
		try {
		driver.findElement(By.xpath("//button[text()='OK']")).click();
		}
		catch(Exception e) {
			e.getMessage();
		}
		Thread.sleep(5000);
		String homePageId= driver.getWindowHandle();
		String altValue=driver.findElement(By.xpath("//a[contains(@href,'facebook')]")).getAttribute("alt");
	//attribute value: IRCTCofficial instagram
		//altValue contains spaces and special characters, so file creation may fail.
		System.out.println("attribute value: "+altValue);
		String fileName = altValue.replaceAll("[^a-zA-Z0-9]", "_");
		System.out.println("new attribute value: "+fileName);
		//TakesScreenshot ts1=(TakesScreenshot)driver;
		driver.findElement(By.xpath("//a[contains(@href,'facebook')]")).click();
		/*
		 * This opens Facebook in a NEW TAB / NEW WINDOW 👉 Selenium does NOT
		 * automatically switch to the new tab 👉 Screenshot is still taken from the old
		 * IRCTC tab
		 */
		Thread.sleep(5000);
		//The screenshot was taken from the home page because the window switch logic compared the iterator instead of the actual window handle.
		//Never switched to the Facebook tab

//Screenshot always captures current active window

//Active window remained IRCTC home page
		//handle is an Iterator object we are comparing it. You must compare the window ID string, not the iterator
		/*Set<String> allWindowHandleLinks=driver.getWindowHandles(); 
		 * Iterator<String> handle=allWindowHandleLinks.iterator(); while(handle.hasNext()) {
		 * if(!handle.equals(homePageId)) { driver.switchTo().window(handle.next());
		 * break; } }
		 */
		//Step1 using iterator - correct
		/*
		 * Set<String> allWindowHandleLinks=driver.getWindowHandles(); Iterator<String>
		 * itr = allWindowHandleLinks.iterator(); while (itr.hasNext()) { String
		 * childWindowId = itr.next(); if (!childWindowId.equals(homePageId)) {
		 * driver.switchTo().window(childWindowId); break; } }
		 */
		//Step1 using foreach - correct
		//Set<String> allWindowHandleLinks=driver.getWindowHandles();
		for (String windowId : driver.getWindowHandles()) {
		    if (!windowId.equals(homePageId)) {
		        driver.switchTo().window(windowId);
		        break;
		    }
		}

		
		File srcFile1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(srcFile1, new File(System.getProperty("user.dir")+ "/" +fileName+"3"+".png"));
		
		
		
		
	}
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
