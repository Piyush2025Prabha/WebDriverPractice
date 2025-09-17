import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import utilPackage.WebDriverUtil;

public class ActionsClassMouseHoverPractice {
	static WebDriver Driver;
	static String URL = "https://istqb.in/";
	
	public static void main(String[] args) throws InterruptedException {
		
		Driver = WebDriverUtil.chooseBrowser("Chrome");
		WebDriverUtil.launchBrowser(URL);
		
		Actions hoverAction = new Actions(Driver);
		int i = 0;
		List<WebElement> headers = Driver.findElements(By.xpath("//div[@id='sp-menu']/div/nav/ul/li"));
		for(WebElement header : headers) {
			
			hoverAction.moveToElement(header).perform();
			Thread.sleep(1000);
			String LinkText = header.getText();
			System.out.println((i+1) + ": " + LinkText);
			i++;
		}
	}

}
