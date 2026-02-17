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

public class DragAndDropAssignment3 {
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
       // WebElement slider1=	 driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span"));
		 Thread.sleep(2000); 
		  int x1=driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span")).getLocation().getX();
		  driver.findElement(By.id("loanamount")).clear();
		  Thread.sleep(2000);
		  driver.findElement(By.id("loanamount")).sendKeys("75,00,000");
		  Thread.sleep(2000);
		  driver.findElement(By.id("loanamount")).sendKeys(Keys.ENTER);
		  Thread.sleep(2000); 
		  int y1=driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span")). getLocation().getX(); Thread.sleep(2000);
		  
		  driver.findElement(By.id("loanamount")).clear();
		  driver.findElement(By.id("loanamount")).sendKeys("50,00,000");
		  driver.findElement(By.id("loanamount")).sendKeys(Keys.ENTER);
		  System.out.println(y1-x1); 
		  Thread.sleep(4000);
		  action.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span")), y1-x1, 0).build().perform();
		  Thread.sleep(4000); 
		  action.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loaninterestslider']/child::span")),150, 0).build().perform();
		  Thread.sleep(4000); 
		  action.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loantermslider']/child::span")), -108, 0).build().perform();
		  System.out.print("updated value: "+ driver.findElement(By.id("loanamount")).getAttribute("value"));
		  Thread.sleep(4000); 
		  
		  
		
		
	}

	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(2000);
        driver.quit();
	}
}
