package linkstesting;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTesting4 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.amazon.in/");
	Thread.sleep(5000);
	driver.manage().window().maximize();
	WebElement block =driver.findElement(By.xpath("//div[text()='Make Money with Us']/parent::div"));
	List<WebElement> allLinks=block.findElements(By.tagName("a"));
	
//using normal for loop
	
	  for(int i=0;i<allLinks.size();i++) {
		  //Problem
			/*
			 * WebElement block =driver.findElement(By.xpath("//div[text()='Make Money with Us']/parent::div"));
			 *  You locate block once before the loop. Then you click a link and
			 * driver.navigate().back(). After navigating back, the DOM reloads, so the old
			 * block reference is now stale. Even if you refresh the links inside the block
			 * (refreshedLinks = block.findElements(...)), block itself is stale, causing
			 * the code to fail. Solution: Re-locate the block inside the loop
			 */
		  System.out.println(i+1);
		  WebElement blockRefreshed = driver.findElement(By.xpath("//div[text()='Make Money with Us']/parent::div"));
		    List<WebElement> refreshedLinks = blockRefreshed.findElements(By.tagName("a"));
		  System.out.println(refreshedLinks.get(i).getText());
		  Thread.sleep(2000);
		  refreshedLinks.get(i).click();
		    System.out.println(driver.getCurrentUrl());
		    System.out.println("------------");
		    driver.navigate().back();
		  
	  }
	 

	driver.quit();
	
}
	


}
