package webelementmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods4 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize()	;	
		Thread.sleep(1000);
		  driver.findElement(By.id("username")).submit();
		  Thread.sleep(1000);
		 // driver.findElement(By.linkText("New User Register Here")).click();
		 // Thread.sleep(3000);
		  //driver.findElement(By.id("username")).submit();
		  Thread.sleep(3000);
		  driver.navigate().to("https://www.amazon.in/");
		  //driver.findElement(By.className("a-button-text")).click();
		  //Thread.sleep(3000);
		  driver.navigate().to("https://adactinhotelapp.com/");
		  System.out.println(driver.findElement(By.linkText("Forgot Password?")).isDisplayed());
		  driver.findElement(By.linkText("Forgot Password?")).click();
		driver.quit();
		                                                     
	}

}

