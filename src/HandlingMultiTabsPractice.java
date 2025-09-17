import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingMultiTabsPractice {
	
	static WebDriver Driver;

	public static void main(String[] args) throws InterruptedException {
		
		Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.navigate().to("https://omayo.blogspot.com/");
		
		WebDriverWait Wait = new WebDriverWait(Driver, Duration.ofSeconds(20));
		Wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("SeleniumTutorial"))).click();
		
		Set<String> tab = Driver.getWindowHandles();
		Iterator<String> It = tab.iterator();
		
		String parentTab = It.next();
		String childTab = It.next();
		
		Driver.switchTo().window(childTab);
		System.out.println("The title if the child tab is: " + Driver.getTitle());
		Thread.sleep(1000);
		Wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='HTML4']/div[1]/table/tbody/tr/td[2]"))).click();
		
		Set<String> tab1 = Driver.getWindowHandles();
		Iterator<String> It2 = tab1.iterator();
		
		String parentChildTab = It2.next();
		String Child1 = It2.next();
		String Child2 = It2.next();
		Driver.switchTo().window(Child2);
		System.out.println("The title if the child tab is: " + Driver.getTitle());
		Thread.sleep(3000);
		Driver.switchTo().window(Child1);
		System.out.println("The title if the child tab is: " + Driver.getTitle());
		Thread.sleep(2000);
		Driver.switchTo().window(parentChildTab);
		System.out.println("The title if the child tab is: " + Driver.getTitle());
		Thread.sleep(1000);
		
		
		
		
	}

}
