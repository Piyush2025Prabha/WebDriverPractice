
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilPackage.WaitUtil;
import utilPackage.WebDriverUtil;

public class UploadingDownloadingPractice {
	
	static WebDriver Driver;
	static String URL = "https://demoqa.com/upload-download";

	public static void main(String[] args) {
		Driver = WebDriverUtil.chooseBrowser("Chrome");
		WebDriverUtil.launchBrowser(URL);
		
		WaitUtil.explicitWaitInit(20);
		WaitUtil.waitForVisibility(By.id("uploadFile")).sendKeys("H:/Star Agile/Capture 1.PNG");;
		
	}

}
