import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utilPackage.WebDriverUtil;

public class GetAttributePractice {
	
	static WebDriver Driver;
	static String URL = "https://www.google.co.in";

	public static void main(String[] args) {
		
		Driver = WebDriverUtil.chooseBrowser("Chrome");
		WebDriverUtil.launchBrowser(URL);
		
		WebElement feature1 = Driver.findElement(By.linkText("About"));
		String link1 = feature1.getDomAttribute("href");
		System.out.println("The About Link is: " + link1);
		
		WebElement feature2 = Driver.findElement(By.linkText("मराठी"));
		System.out.println(feature2.getText());
		String link2 = feature2.getDomAttribute("href");
		System.out.println("The Marathi Link is: " + link2);
	}

}
