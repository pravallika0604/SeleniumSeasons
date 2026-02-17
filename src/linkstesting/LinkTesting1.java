package linkstesting;

//import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTesting1 {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://adactinhotelapp.com/");
	driver.manage().window().maximize();
	List<WebElement> allLinks=driver.findElements(By.tagName("a"));
	//System.out.println(allLinks); - it prints the memory reference (toString value) of each WebElement
	System.out.println("no of links:"+allLinks.size());
//using normal for loop
	
	  for(int i=0;i<allLinks.size();i++) {
	  System.out.println(allLinks.get(i).getText()); }
	 
//using for each loop
	/*
	 * for (WebElement webElement : allLinks) {
	 * System.out.println(webElement.getText()); }
	 */
//using iterator()
	/*
	 * Iterator<WebElement> it =allLinks.iterator(); while(it.hasNext()) {
	 * System.out.println(it.next().getText()); }
	 */
	

	driver.quit();
	
}
	


}
