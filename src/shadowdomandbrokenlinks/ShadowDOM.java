package shadowdomandbrokenlinks;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShadowDOM {
	WebDriver driver;

	@BeforeMethod
	public void setUp() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("http://watir.com/examples/shadow_dom.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@Test
	public void ShadowDOMTest1() throws InterruptedException {
		//NoSuchElementException:no such element: Unable to locate element:
	//	driver.findElement(By.xpath("//input[@type='text']"));
		//first find the shadow host
		WebElement shadowHost=driver.findElement(By.xpath("//div[@id='shadow_host']"));
		SearchContext shadowRoot=shadowHost.getShadowRoot();
		Thread.sleep(1000);
		shadowRoot.findElement(By.cssSelector("input[type='text']")).sendKeys("selenium");
		Thread.sleep(4000);
		
		
	}

	@AfterMethod
	public void teardown() throws InterruptedException {
		driver.quit();
		Thread.sleep(1000);
	}

}
