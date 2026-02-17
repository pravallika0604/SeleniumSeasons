package javascriptexecutorandscreenshots;



import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class javaScriptDemo2 {
	WebDriver driver;
@BeforeMethod

public void setUP() throws InterruptedException {
	 driver =new ChromeDriver();
	driver.get("https://www.pepperfry.com/");
	driver.manage().window().maximize();
	Thread.sleep(5000);
}
@Test
public void javaScriptDemoTest() throws InterruptedException {
	
	try {
	driver.findElement(By.xpath("//a[@class='close-modal']")).click();
	Thread.sleep(4000);
	}
	catch(NoSuchElementException e) {
		System.out.println(e.getMessage());
	}
	WebElement element=driver.findElement(By.xpath("//div[text()='Sell on Pepperfry']"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].click()",element);
	Thread.sleep(2000);
	
	
	//driver.findElement(By.xpath("//div[text()='Sell on Pepperfry']")).click();
	Thread.sleep(3000);
	

}
@AfterMethod
public void tearDown() {
	driver.quit();
}

}
