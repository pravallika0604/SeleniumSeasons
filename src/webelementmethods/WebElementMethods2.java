package webelementmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods2 {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		//System.out.println(driver.findElement(By.id("username")).getAttribute("class"));
		//System.out.println(driver.findElement(By.id("username")).getAttribute("link"));
		
		//System.out.println(driver.findElement(By.id("username_span")).getCssValue("font-size"));
		//System.out.println(driver.findElement(By.id("username_span")).getCssValue("color"));
		
		  driver.findElement(By.id("login")).click();
		   System.out.println(driver.findElement(By.className("login_error")).getText());

		
		driver.quit();
		
	}

}
