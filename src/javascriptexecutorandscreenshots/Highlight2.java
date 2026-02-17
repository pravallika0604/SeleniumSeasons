package javascriptexecutorandscreenshots;





import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Highlight2 {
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
	WebElement userNameTestbox=driver.findElement(By.id("username"));
	JavascriptExecutor js= (JavascriptExecutor) driver;
	js.executeScript("arguments[0].style.border='3px solid red'", userNameTestbox);
	Thread.sleep(5000);
	//driver.findElement(By.id("username")).sendKeys("reyaz0808");
	WebElement passwordTestbox=driver.findElement(By.id("password"));
	js.executeScript("arguments[0].style.border='3px solid red'", passwordTestbox);
	//driver.findElement(By.id("password")).sendKeys("reyaz123");
	//driver.findElement(By.id("login")).click();
	Thread.sleep(5000);

}
@AfterMethod
public void tearDown() {
	driver.quit();
}

}
