package webdrivermethods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods2 {

	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		WebDriver driver=new ChromeDriver();
		driver .get("http://adactinhotelapp.com/");
		driver.manage().window().maximize();
		//Thread.sleep(3000);
		System.out.println(driver.getTitle());
		driver.findElement(By.linkText("Forgot Password?")).click();
		//Thread.sleep(3000);
		System.out.println(driver.getTitle());
		driver.navigate().back();
		System.out.println(driver.getTitle());
		//Thread.sleep(3000);
		driver.navigate().forward();
		System.out.println(driver.getTitle());
		//Thread.sleep(3000);
		driver.navigate().to("https://chatgpt.com/");
		System.out.println(driver.getTitle());
		//Thread.sleep(3000);
		URL obj=new URL("https://adactinhotelapp.com/");
		driver.navigate().to(obj);	
		//Thread.sleep(3000);
		URL concatenate =new URL(obj,"/ForgotPassword.php");
		Thread.sleep(3000);
		driver.navigate().to(concatenate);	
		Thread.sleep(3000);
		driver.quit();
		
		
		
		
	}

}
