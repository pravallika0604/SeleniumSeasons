package browserLaunching;

import org.openqa.selenium.edge.EdgeDriver;

//import io.github.bonigarcia.wdm.WebDriverManager;
//import org.openqa.selenium.firefox.FirefoxDriver;

public class EdgeLaunch1 {

	public static void main(String[] args) {
		//WebDriverManager.edgedriver().setup();
		//System.setProperty("webdriver.edge.driver", "C:\\eclipse\\Jars\\edgedriver_win64\\msedgedriver.exe");
		new EdgeDriver();
		//new FirefoxDriver();

	}

}
