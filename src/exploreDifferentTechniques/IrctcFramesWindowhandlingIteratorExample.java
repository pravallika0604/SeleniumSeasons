package exploreDifferentTechniques;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class IrctcFramesWindowhandlingIteratorExample {
	WebDriver driver;
@BeforeMethod
public void setUP() {
	driver =new ChromeDriver();
	driver.get("https://www.irctc.co.in/nget/train-search");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
}
@Test
//exploreDifferentTechniquesPackageIrctcFramesWindowhandlingIteratorExampleClassExampleExplanation
//see this doc in d drive
public void IrctcFramesWindowhandlingIteratorExampleTest() throws InterruptedException {
	//ElementNotInteractableException: 
	//bec page is not fully loaded and i am trying to focus on element
	//adding implict wait
	driver.findElement(By.xpath("//button[contains(normalize-space(),'OK')]")).click();
	String homePageWindowId=driver.getWindowHandle();
	List<WebElement> allLinks=driver.findElements(By.xpath("//span[contains(text(),'social networks')]/parent::div//a[@href]"));
	for(int i=0;i<allLinks.size();i++) {
		System.out.println("Link" + i);
		Thread.sleep(500);
		//ElementClickInterceptedException
		//In the Link9 -A Google ad iframe is appearing on top of the social-media link, so Selenium clicks the ad, not your link.
		WebElement link=allLinks.get(i);
		//JavaScript clicks the element directly in the browser DOM
		//✔️ It bypasses UI layers like ads
		JavascriptExecutor js =(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", link);
		Set<String> windowHandles=driver.getWindowHandles();
		Iterator<String> it=windowHandles.iterator();
		while(it.hasNext()) {
			String childWindow=it.next();
			
			if(!childWindow.equals(homePageWindowId)) {
				
			
			driver.switchTo().window(childWindow);
			System.out.println("child title: " +driver.getTitle());
			Thread.sleep(500);
			driver.close();
			driver.switchTo().window(homePageWindowId);
			System.out.println("Parent title: " +driver.getTitle());
			//driver.switchTo().window(newWindow1);
			}
			
		}
		
		
		
	}
	Thread.sleep(3000);
	
}
@AfterMethod
public void teardown() {
	driver.quit();
}
}
