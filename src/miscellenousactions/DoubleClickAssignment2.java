package miscellenousactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DoubleClickAssignment2 {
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
	//here sometime i am getting "org.openqa.selenium.ElementNotInteractableException:element not interactable"
	//after opening website and clicking on intractions
	//action.moveToElement(driver.findElement(By.xpath("//a[text()='Double Click']")))
   // .click();
	//because the submenu is not open yet, so the <a> tag is present in DOM but not visible.
	//so before performing click() give some sleep
	//so added this .moveToElement(driver.findElement(By.xpath("//a[text()='Double Click']"))).pause(2000).click()
	Thread.sleep(3000);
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
	int count=0;
	for(int i=0;i<5;i++) {
		action.doubleClick(driver.findElement(By.xpath("//button[text()='Double Click']"))).build().perform();
		Thread.sleep(3000);
		count++;
	}
	System.out.println(count);
	
	
}
@AfterMethod
public void teardown() throws InterruptedException {
	Thread.sleep(3000);
	driver.quit();
}
}
