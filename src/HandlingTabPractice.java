import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingTabPractice {
	
	static WebDriver Driver;
	
	public static void main(String[] args) {
		
		Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.navigate().to("https://demoqa.com/browser-windows");
		
		Driver.findElement(By.id("tabButton")).click();
		
		Set<String> tab = Driver.getWindowHandles();
		Iterator<String> It = tab.iterator();
		
		String MainTab = It.next();
		String NextTab = It.next();
		
		Driver.switchTo().window(NextTab);
		System.out.println("The title of the child page is: " + Driver.getTitle());
		WebElement Message = Driver.findElement(By.id("sampleHeading"));
		System.out.println("The message on the new tab is: " + Message.getText());
		
		Driver.switchTo().window(MainTab);
		System.out.println("The title of the main page is: " + Driver.getTitle());
	}

}
