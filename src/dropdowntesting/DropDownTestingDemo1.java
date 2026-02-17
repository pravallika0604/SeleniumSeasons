package dropdowntesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownTestingDemo1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		
		  driver.navigate().to("https://www.amazon.in/");
		  driver.manage().window().maximize();		  
		  Thread.sleep(3000);
		  System.out.println(driver.findElement(By.id("searchDropdownBox")).isDisplayed());
		//  Thread.sleep(3000);
		  //driver.findElement(By.id("searchDropdownBox")).click();
		  //Thread.sleep(3000);
		  driver.findElement(By.id("searchDropdownBox")).sendKeys("Gift Cards");
		  driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Birthday cards for mother ");
		  Thread.sleep(3000);
		  driver.findElement(By.id("nav-search-submit-button")).click();
		  Thread.sleep(3000);
		  driver.navigate().to("https://www.ebay.com/");
		  driver.findElement(By.id("gh-cat")).sendKeys("Music");
		  Thread.sleep(3000);
		  driver.findElement(By.id("gh-search-btn")).click();
		  Thread.sleep(3000);
		driver.quit();
		
	}

}

