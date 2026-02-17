package shadowdomandbrokenlinks;


import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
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

public class BrokenLinks {
	WebDriver driver;

	@BeforeMethod
	public void setUp() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@Test
	//Refer D:\brokenlinks.docx
	public void BrokenLinksTest1() throws InterruptedException, IOException {
		List<WebElement> allLinks=driver.findElements(By.tagName("a"));
		URL url = null;
		HttpURLConnection connection =null;
		for (WebElement link : allLinks) {
			String href =link.getAttribute("href");
			

			// Skip empty or invalid links
	        if (href == null || href.isEmpty() || href.startsWith("javascript") || href.startsWith("#")) {
	            continue;
	        }

			url=new URL(href );
			connection =(HttpURLConnection)url.openConnection();
			/*
			 * connection.setRequestMethod("HEAD"); connection.setConnectTimeout(5000);
			 * connection.connect();
			 */
			int responseCode=connection .getResponseCode();
			if(responseCode>400) {
				System.out.println("broken link:"+ link.getText()+"Response code"+responseCode);
			
		}
			else {
				System.out.println("valid link"+link.getText()+"Status code"+responseCode);
			
			}
			connection.disconnect();
			
			
			
	//URL url = new URL(href);

	/*
	 * What it does: 
	 * Creates a URL object from the link string.
	 * 
	 * Why needed: 
	 * Java cannot open a connection using a plain string; it must be
	 * converted into a URL object.
	 * 
	 * Example:
	 *  If href = "https://adactinhotelapp.com/", this line converts it into
	 * a usable URL. //
	 */		
		}
		
		
		
		
		
	}

	@AfterMethod
	public void teardown() throws InterruptedException {
		driver.quit();
		Thread.sleep(3000);
	}

}
