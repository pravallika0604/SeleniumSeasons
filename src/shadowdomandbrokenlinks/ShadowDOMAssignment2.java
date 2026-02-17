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

public class ShadowDOMAssignment2 {
	WebDriver driver;

	@BeforeMethod
	public void setUp() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.salesforce.com/in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@Test
	public void ShadowDOMAssignmentTest() throws InterruptedException {

		
		  WebElement shadowHost1=driver.findElement(By.cssSelector(" hgf-c360nav[data-lwr-props-id='lwcpropse618']"));
		  System.out.println("successfuly shadowHost1 executed");
		  SearchContext shadowRoot1=shadowHost1.getShadowRoot(); 
		  WebElement shadowHost2=shadowRoot1.findElement(By.cssSelector("hgf-c360login[aria-haspopup='true']"));
		  System.out.println("successfuly shadowHost2 executed");
		  SearchContext shadowRoot2=shadowHost2.getShadowRoot(); 
		  Thread.sleep(1000); 
		  shadowRoot2.findElement(By.cssSelector("hgf-popover:nth-child(5) > hgf-button:nth-child(1) > span:nth-child(2)")).click();
         System.out.println("successfuly shadowHost3 executed");
		  
		  Thread.sleep(4000);

		  shadowRoot2.findElement(By.cssSelector("a[href='https://login.salesforce.com/?locale=in']")).click();
		  System.out.println("successfuly shadowHost4 executed");
		  
		  Thread.sleep(4000);
		
		  
		 
	}

	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
		
	}

}
