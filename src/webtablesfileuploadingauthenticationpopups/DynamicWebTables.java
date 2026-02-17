package webtablesfileuploadingauthenticationpopups;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class DynamicWebTables {
	WebDriver driver;
@BeforeMethod
public void setUp() {
	driver=new ChromeDriver();
	driver.get("https://www.timeanddate.com/worldclock/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
}
@Test
public void DynamicWebTablesTest() {
	
	WebElement table=driver.findElement(By.xpath("//table/tbody"));
	List<WebElement> allrows=table.findElements(By.tagName("tr"));
			for (WebElement row : allrows) {
				List<WebElement> allcolumns =row.findElements(By.tagName("td"));
				for (WebElement column : allcolumns) {
					System.out.print(column.getText()+"\t");
				}
				System.out.println();
			}
			
	
}
@AfterMethod
public void teardown() {
driver.quit();	
}
}


