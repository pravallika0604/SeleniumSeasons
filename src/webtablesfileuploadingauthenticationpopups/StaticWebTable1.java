package webtablesfileuploadingauthenticationpopups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class StaticWebTable1 {
	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@Test
	public void StaticWebTable1Test1() {
		// lets find some common xpath for 1st row all 1st columns
		/*
		 * /html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[1]/td[1]/a
		 * /html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[2]/td[1]/a
		 * /html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[3]/td[1]/a
		 * ... .... ...
		 * /html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[36]/td[1]/
		 * a
		 */
		// table/tbody/tr[1]/td[1]/a
		// printing 1st column data
		String part1 = "//table/tbody/tr[";
		String part2 = "]/td[1]";

		for (int i = 1; i <= 36; i++) {
			System.out.println(driver.findElement(By.xpath(part1 + i + part2)).getText());
		}
	}

	@Test
	public void StaticWebTable1Test2() {
		// printing 3rd column data

		String part3 = "//table/tbody/tr[";
		String part4 = "]/td[3]";

		for (int i = 1; i <= 36; i++) {
			System.out.println(driver.findElement(By.xpath(part3 + i + part4)).getText());
		}
	}

	@Test
	public void StaticWebTable1Test3() {
		// printing all rows and columns

		String part5 = "//table/tbody/tr[";
		String part6 = "]/td[";
		String part7 = "]";

		for (int i = 1; i <= 36; i++) {
			for (int j = 1; j <= 8; j++) {
				System.out.print(driver.findElement(By.xpath(part5+i+part6+j+part7)).getText() + "\t");
			}
			System.out.println();
		}
	}



	@AfterMethod
	public void teardown() {
		driver.quit();
	}
}
