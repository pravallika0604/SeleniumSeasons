package baseforwindowhandling5;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WindowHandling {
public static void switchToWindow(WebDriver driver,String title) {
		Set<String> allWindowHandles=driver.getWindowHandles();
		Iterator<String> it=allWindowHandles.iterator();
		while(it.hasNext()) {
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals(title)) {
				break;
			}
		}
		
	}

}
