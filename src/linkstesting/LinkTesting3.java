package linkstesting;

// if you got StaleElementReferenceException - use this 
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTesting3 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
	driver.manage().window().maximize();
	List<WebElement> allLinks=driver.findElements(By.tagName("a"));
	System.out.println("no of links:"+allLinks.size());
//using normal for loop
	
	  for(int i=0;i<allLinks.size();i++) {
			/*
			 * //Exception in thread "main"
			 * org.openqa.selenium.StaleElementReferenceException: stale element reference:
			 * stale element not found
			 */
		  
		  //need to re-find the elements after navigating back:
		  List<WebElement> refreshedLinks = driver.findElements(By.tagName("a"));
		    WebElement link = refreshedLinks.get(i);
		    System.out.println(i+1);

		    System.out.println(link.getText());
		    link.click();
		    Thread.sleep(2000);
		    System.out.println(driver.getCurrentUrl());
		    System.out.println("------------");
		    driver.navigate().back();
	  }
	 

	driver.quit();
	
}
	


}
