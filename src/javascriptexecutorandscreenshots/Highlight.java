package javascriptexecutorandscreenshots;



import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Highlight {
	WebDriver driver;
@BeforeMethod

public void setUP() throws InterruptedException {
	 driver =new ChromeDriver();
	driver.get("https://adactinhotelapp.com/");
	driver.manage().window().maximize();
	Thread.sleep(5000);
}
@Test
public void HighlightTest() throws InterruptedException {
	
	driver.findElement(By.id("username")).sendKeys("reyaz0808");
	driver.findElement(By.id("password")).sendKeys("reyaz123");
	driver.findElement(By.id("login")).click();
	Thread.sleep(3000);
	Assert.assertEquals(driver.getTitle(), "Adactin.com - Search Hotel");
	
	

}
@AfterMethod
public void tearDown() {
	driver.quit();
}

}
