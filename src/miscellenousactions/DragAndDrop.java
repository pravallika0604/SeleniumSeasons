package miscellenousactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DragAndDrop {
	WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/droppable/");  
	}

	@Test
	public void DragAndDropTest() throws InterruptedException {
		Actions action =new Actions(driver);
		//newly added code after NoSuchElementException 
		driver.switchTo().frame(0);
		/*
		 * FAILED: miscellenousactions.DragAndDrop.DragAndDropTest
		 * org.openqa.selenium.NoSuchElementException: no such element: Unable to locate
		 * element: {"method":"xpath","selector":"//div[@id='draggable']"}
		 */
		//action.dragAndDrop(driver.findElement(By.xpath("//div[@id='draggable']")), driver.findElement(By.xpath("//div[@id='droppable']"))).build().perform();
		//action.dragAndDrop(driver.findElement(By.xpath("//p[text()='Drag me to my target']")), driver.findElement(By.xpath("//p[text()='Drop here']"))).build().perform();
		//action.dragAndDrop(driver.findElement(By.xpath("//div[@id='draggable']")), driver.findElement(By.xpath("//div[@id='droppable']"))).build().perform();
		Thread.sleep(2000);
		action.dragAndDrop(driver.findElement(By.xpath("//p[text()='Drag me to my target']")), driver.findElement(By.xpath("//p[text()='Drop here']"))).build().perform();
		Thread.sleep(2000);
	}

	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(2000);
driver.quit();
	}
}
