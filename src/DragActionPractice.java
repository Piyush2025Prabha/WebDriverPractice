import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import utilPackage.WaitUtil;
import utilPackage.WebDriverUtil;

public class DragActionPractice {

	static WebDriver Driver;
	static String URL = "https://jqueryui.com/draggable/";
	static Actions drag;
	
	public static void main(String[] args) {
		Driver = WebDriverUtil.chooseBrowser("Chrome");
		WebDriverUtil.launchBrowser(URL);
		drag = new Actions(Driver);
		WaitUtil.explicitWaitInit(20);
		WebElement iframe = WaitUtil.waitForVisibility(By.className("demo-frame"));
		
		Driver.switchTo().frame(iframe);
		
		WebElement dragElement = WaitUtil.waitForVisibility(By.id("draggable"));
		drag.dragAndDropBy(dragElement, 214, 149).perform();
		
		
	}

}
