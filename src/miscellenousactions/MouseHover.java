package miscellenousactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class MouseHover {
	WebDriver driver;
@BeforeClass
public void setUP() {
    driver=new ChromeDriver();
	driver.get("https://www.kvb.bank.in/");
	driver.manage().window().maximize();	
}
@Test 
public void mouseHoverTest() throws InterruptedException {
	Actions action=new Actions(driver);
//	action.moveToElement(driver.findElement(By.xpath("//a[text()='Personal']"))).perform();
	action.moveToElement(driver.findElement(By.xpath("//a[text()='Personal']")))
	           .pause(2000)
	          .moveToElement(driver.findElement(By.xpath("//a[text()='Loans ']")))
	          .pause(2000)
	          .click(driver.findElement(By.xpath("//a[text()='Two Wheeler Loan']")))
	          .pause(2000)
	           .build().perform();
	
	

	Thread.sleep(2000);
	
}
@AfterMethod
public void teardown() throws InterruptedException {
	Thread.sleep(3000);
	driver.quit();
}
}
