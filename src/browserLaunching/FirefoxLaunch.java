package browserLaunching;

//import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class FirefoxLaunch {

	public static void main(String[] args) {
		//System.setProperty("webdriver.firefox.driver", "C:\\eclipse\\Jars\\geckodriver-v0.36.0-win64\\geckodriver.exe");
		//WebDriverManager.firefoxdriver().setup();
		new FirefoxDriver();

	}

}
