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

public class javaScriptDemo3 {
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
	JavascriptExecutor js=(JavascriptExecutor)driver;
	WebElement element=driver.findElement(By.xpath("//div[text()='Sell on Pepperfry']"));
	//step1: finding element and clicking it without scrolling 
	//js.executeScript("arguments[0].click();", element);
	//step2: we can also do it by scrolling; Scroll and click using JavaScript.
	//js.executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", element);
	//Step3: scroll first, then click
	js.executeScript("arguments[0].scrollIntoView(true)", element);
	js.executeScript("arguments[0].click();", element);

	Thread.sleep(2000);
	Thread.sleep(3000);
	

}
@AfterMethod
public void tearDown() {
	driver.quit();
}

}
