package miscellenousactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DoubleClickAssignment3 {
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
	//here at first the 1st ststement not executed
	//bec I never called .perform() on the first action sequence.
	//.perform(); i not called this method at last of sttement
	/*
	 * So Selenium never executes this action. It just creates the action chain in
	 * memory, using the old WebElements.
	 * perform() is the command that actually executes the Actions in Selenium.
   *Without perform(), Selenium does NOT run any mouse/keyboard action — it only builds the action sequence in memory.
	 * perform() tells Selenium:

“Now execute all the actions I have queued.”

Think of it like clicking RUN after writing steps.
	 * Those elements stay stored inside the action object.
	 * Step 1 — Build the steps

You describe the steps:

action.moveToElement(btn).click();


But Selenium only stores this in memory.
It does NOT run it.

✔ Step 2 — Execute the steps

You must tell Selenium:

action.perform();


Now Selenium executes everything in the chain step by step:

move mouse

hover

click

pause

double-click

right-click

drag & drop

Without this, Selenium never executes the chain.
	 */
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
	for(int i = 0; i < 5; i++) {
	    WebElement btn = driver.findElement(By.xpath("//button[normalize-space()='Double Click']"));
	    action.doubleClick(btn).perform();
	    Thread.sleep(1000);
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
