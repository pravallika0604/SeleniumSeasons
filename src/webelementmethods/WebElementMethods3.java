package webelementmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods3 {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		System.out.println(driver.findElement(By.id("username_span")).getCssValue("font-size"));
		System.out.println(driver.findElement(By.id("username_span")).getCssValue("color"));
		/*
		 driver.findElement(By.id("username")).sendKeys("reyaz0806");
		   driver.findElement(By.id("password")).sendKeys("reyaz123");
		 driver.findElement(By.id("login")).click();
		*/
		System.out.println(driver.findElement(By.id("username_span")).isDisplayed());
		//System.out.println(driver.findElement(By.id("username_span")).getText());
		
		 driver.findElement(By.id("login")).click();
		 System.out.println(driver.findElement(By.id("username_span")).isDisplayed());
			System.out.println(driver.findElement(By.id("username_span")).getText());
			System.out.println(driver.findElement(By.id("username_span")).getLocation().getX());
			System.out.println(driver.findElement(By.id("username_span")).getLocation().getY());
			System.out.println(driver.findElement(By.id("username_span")).getLocation().getY());
			System.out.println(driver.findElement(By.id("username_span")).getSize().getHeight());
			System.out.println(driver.findElement(By.id("username_span")).getSize().getWidth());
			System.out.println(driver.findElement(By.id("username_span")).getRect().getHeight());
			System.out.println(driver.findElement(By.id("username_span")).getRect().getWidth());
			System.out.println(driver.findElement(By.id("username_span")).getRect().getX());
			System.out.println(driver.findElement(By.id("username_span")).getRect().getY());
			System.out.println(driver.findElement(By.id("login")).isEnabled());
			
					driver.quit();
			
		
	}

}
