import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import utilPackage.WaitUtil;
import utilPackage.WebDriverUtil;

public class DragDropActionPractice {
	
	static WebDriver Driver;
	static String URL = "https://jqueryui.com/droppable/";
	static Actions drag;
	
	public static void main(String[] args) {
		
		Driver = WebDriverUtil.chooseBrowser("Chrome");
		WebDriverUtil.launchBrowser(URL);
		
		WaitUtil.explicitWaitInit(20);
		WebElement iframe = WaitUtil.waitForVisibility(By.className("demo-frame"));
		
		Driver.switchTo().frame(iframe);
		drag = new Actions(Driver);
		WebElement dragElement = WaitUtil.waitForVisibility(By.id("draggable"));
		WebElement dropElement = WaitUtil.waitForVisibility(By.id("droppable"));
		drag.dragAndDrop(dragElement, dropElement).perform();
		
		

	}

}
