package miscellenousactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DoubleClickAssignment4 {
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
	Thread.sleep(4000);
action.moveToElement(driver.findElement(By.xpath("//button[contains(text(),'Intractions')]")))
	.pause(4000)
	.moveToElement(driver.findElement(By.xpath("//a[text()='Double Click']"))).pause(2000)
	.click().build().perform();;
	Thread.sleep(3000);
action.moveToElement(driver.findElement(By.xpath("//button[contains(text(),'Intractions')]")))
	.pause(4000)
	.moveToElement(driver.findElement(By.xpath("//a[text()='Double Click']")))
	.click()
	.pause(4000)
	.build().perform();
	Thread.sleep(3000);
while(true) {
WebElement s=driver.findElement(By.xpath("//button[normalize-space()='Double Click']"));
action.doubleClick(s).perform();
String text=driver.findElement(By.xpath("//p[@id='Selenium']")).getText();
/*
 * if(text.contains("5")) { break; }
 */
if(text.equals("Count = 5")){
	break;
}
}

// in dom i have - getText() for visible labels 
	//For normal text (labels, div, span, etc.), we use .getText(); 
	String text = driver.findElement(By.id("Selenium")).getText();  
	System.out.println(text);
	

	
	
}
@AfterMethod
public void teardown() throws InterruptedException {
	Thread.sleep(3000);
	driver.quit();
}
}
