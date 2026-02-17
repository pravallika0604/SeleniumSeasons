package miscellenousactions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DragAndDropAssignment2 {
	WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://emicalculator.net/");  
	}

	@Test
	public void DragAndDropAssignmentTest() throws InterruptedException {
		Thread.sleep(2000);
		
		Actions action =new Actions(driver); 
		Thread.sleep(2000); 
		WebElement slider = driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span"));
		 int x=slider.getLocation().getX(); 
		driver.findElement(By.id("loanamount")).clear();
		  Thread.sleep(2000);
		  driver.findElement(By.id("loanamount")).sendKeys("75,00,000");
		  Thread.sleep(2000);
		  driver.findElement(By.id("loanamount")).sendKeys(Keys.ENTER);
		  Thread.sleep(2000); 
		  int y= slider. getLocation().getX(); 
		  Thread.sleep(2000);
		  driver.findElement(By.id("loanamount")).clear();
		  driver.findElement(By.id("loanamount")).sendKeys("50,00,000");
		  driver.findElement(By.id("loanamount")).sendKeys(Keys.ENTER);
		  System.out.println(y-x);
		  Thread.sleep(5000);
		  action.dragAndDropBy(slider, y-x, 0).build().perform();

           Thread.sleep(2000);

        // Read updated value
        String updatedValue = driver.findElement(By.id("loanamount")).getAttribute("value");
        System.out.println("Loan Amount After Slider Move: " + updatedValue);
    
		/*
		 * Actions action =new Actions(driver); 
		 * driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span"))
		 * Thread.sleep(2000); 
		 * int x=(driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span")). getLocation().getX());
		 * driver.findElement(By.id("loanamount")).clear();
		 * Thread.sleep(2000);
		 * driver.findElement(By.id("loanamount")).sendKeys("75,00,000");
		 * Thread.sleep(2000);
		 * driver.findElement(By.id("loanamount")).sendKeys(Keys.ENTER);
		 * Thread.sleep(2000); 
		 * int y=driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span")).
		 * getLocation().getX(); Thread.sleep(2000);
		 * driver.findElement(By.id("loanamount")).clear();
		 * driver.findElement(By.id("loanamount")).sendKeys("50,00,000");
		 * driver.findElement(By.id("loanamount")).sendKeys(Keys.ENTER);
		 * System.out.println(y-x); Thread.sleep(2000);
		 * //System.out.println(driver.findElement(By.xpath(
		 * "//div[@id='loanamountslider']/child::span")).getLocation().getX());
		 * //.getLocation().getX() action.dragAndDropBy(driver.findElement(By.xpath(
		 * "//div[@id='loanamountslider']/child::span")),80 , 0);
		 * 
		 * Thread.sleep(2000); Thread.sleep(2000);
		 */
	}

	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(2000);
        driver.quit();
	}
}
