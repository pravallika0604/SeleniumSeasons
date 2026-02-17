package miscellenousactions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DragAndDropAssignment {
	WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://emicalculator.net/");  
	}

	@Test
	public void DragAndDropAssignmentTest() throws InterruptedException {
		Actions action =new Actions(driver);
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span")).getLocation().getX());
		driver.findElement(By.id("loanamount")).clear();
		Thread.sleep(2000);
		driver.findElement(By.id("loanamount")).sendKeys("75,00,000");
		Thread.sleep(2000);
		driver.findElement(By.id("loanamount")).sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span")).getLocation().getX());
		//System.out.println(driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span")).getLocation().getX());
		//.getLocation().getX()
       //action.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span")), 0, 0)
		Thread.sleep(2000);
		Thread.sleep(2000);
	}

	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(2000);
        driver.quit();
	}
}
