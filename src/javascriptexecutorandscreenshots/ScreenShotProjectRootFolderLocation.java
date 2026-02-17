package javascriptexecutorandscreenshots;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ScreenShotProjectRootFolderLocation {
	
	WebDriver driver;
	@BeforeMethod
	public void setUP() throws InterruptedException {
		 driver =new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}
	@Test
	public void ScreenShot1Test() throws InterruptedException, IOException {
		//down casting
	//TakesScreenshot ts =(TakesScreenshot)driver;
		File srcFile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(srcFile, new File(System.getProperty("user.dir")+"//Adactin1.jpeg"));
		
	}
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
