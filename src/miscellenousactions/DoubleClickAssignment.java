package miscellenousactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DoubleClickAssignment {
	WebDriver driver;
@BeforeClass
public void setUP() {
    driver=new ChromeDriver();
	driver.get("https://selenium-prd.firebaseapp.com/");
	driver.manage().window().maximize();	
}
@Test 
public void mouseHoverTest() throws InterruptedException {
	driver.findElement(By.id("email_field")).sendKeys("admin123@gmail.com");
	driver.findElement(By.id("password_field")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[text()='Login to Account']")).click();
	Thread.sleep(4000);
	
	Actions action=new Actions(driver);
	for(int i=0;i<2;i++) {
	action.moveToElement(driver.findElement(By.xpath("//button[contains(text(),'Intractions')]")))
	.pause(2000)
	.moveToElement(driver.findElement(By.xpath("//a[text()='Double Click']")))
	.click()
	.pause(2000)
	.build().perform();
	}
	int count=6;
	for(int i=0;i<count;i++) {
	driver.findElement(By.xpath("//button[text()='Double Click']")).click();
	Thread.sleep(2000);
	
	}
	Thread.sleep(2000);
	
}
@AfterMethod
public void teardown() throws InterruptedException {
	Thread.sleep(3000);
	driver.quit();
}
}
