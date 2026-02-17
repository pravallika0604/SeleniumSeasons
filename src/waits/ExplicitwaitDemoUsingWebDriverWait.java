package waits;



import java.time.Duration;

import org.openqa.selenium.By;


import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ExplicitwaitDemoUsingWebDriverWait {
	WebDriver driver;
	@BeforeMethod
	public void setUP() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/slow-calculator.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	@Test
	public void ExplicitwaitDemo1Test() throws InterruptedException {
		
	driver.findElement(By.xpath("//span[text()='2']")).click();
	driver.findElement(By.xpath("//span[text()='+']")).click();
	driver.findElement(By.xpath("//span[text()='3']")).click();
	driver.findElement(By.xpath("//span[text()='=']")).click();
	//Thread.sleep(3000);
	driver.findElement(By.xpath("//div[@class='screen']")).getText();
	WebDriverWait myWait=new WebDriverWait(driver,Duration.ofSeconds(30));
	myWait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.xpath("//span[@id=\"spinner\"]")))); 
	Assert.assertEquals(driver.findElement(By.xpath("//div[@class='screen']")).getText(), "5");
	//output: //java.lang.AssertionError: expected [5] but found [2+3]; still it is in loading phase
	//still loading button is invisible we need to give the wait that is explicit wait
	
	
	
	}
	@AfterMethod
	public void teardown() {
		driver.quit();
	}

}
