package utilPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class WebDriverUtil {
	
	static WebDriver Driver;
	static String Browser;
	public static WebDriver chooseBrowser(String Browser) {
		
		switch (Browser) {
		case "Chrome": {			
			Driver = new ChromeDriver();
			break;
		}
		case "Edge": {			
			Driver = new EdgeDriver();
			break;
		}
		case "Safari": {	
			Driver = new SafariDriver();
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + Browser);
		}
		
		return Driver;
	}
	public static void launchBrowser(String URL) {
		Driver.manage().window().maximize();
		Driver.get(URL);		
	}

}
