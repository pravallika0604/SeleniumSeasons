package dropdowntesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownTestingDemo2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		
		  driver.navigate().to("https://www.amazon.in/");
		  driver.manage().window().maximize();		  
		  Thread.sleep(3000);
		  new Select(driver.findElement(By.id("searchDropdownBox"))).selectByIndex(12);
		  Thread.sleep(3000);
		  new Select(driver.findElement(By.id("searchDropdownBox"))).selectByValue("search-alias=mobile-apps");
		  Thread.sleep(3000);
		  new Select(driver.findElement(By.id("searchDropdownBox"))).selectByVisibleText("Beauty");
		  Thread.sleep(3000);
		  driver.findElement(By.id("nav-search-submit-button")).click();
		  Thread.sleep(3000);
		
		driver.navigate().to("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).click();
		 new Select(driver.findElement(By.id("day"))).selectByIndex(3);
		 Thread.sleep(3000);
		 new Select(driver.findElement(By.id("month"))).selectByValue("4");
		 Thread.sleep(3000);
		 new Select(driver.findElement(By.id("year"))).selectByVisibleText("2001");
		 Thread.sleep(5000);
		 driver.quit();
		
	}

}

