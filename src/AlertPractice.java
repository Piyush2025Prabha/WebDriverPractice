import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utilPackage.WebDriverUtil;

public class AlertPractice {
	static WebDriver Driver;
	static String URL = "https://the-internet.herokuapp.com/javascript_alerts";
	public static void main(String[] args) {
		Driver = WebDriverUtil.chooseBrowser("Edge");
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebDriverUtil.launchBrowser(URL);
		Alert Alt;
		
		Driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		Alt = Driver.switchTo().alert();
		System.out.println("Text of Normal Alert is: " + Alt.getText());
		Alt.accept();
		Driver.switchTo().defaultContent();
		WebElement message = Driver.findElement(By.id("result"));
		System.out.println("The message after accepting is: " + message.getText());
		
		Driver.findElement(By.xpath("//button[normalize-space() = 'Click for JS Confirm']")).click();
		Alt = Driver.switchTo().alert();
		System.out.println("The Confirmation Alert Text is: " + Alt.getText());
		Alt.accept();
		Driver.switchTo().defaultContent();
		System.out.println("The message after accepting is: " + message.getText());
		
		Driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Alt = Driver.switchTo().alert();
		System.out.println("The Prompt Alert text is: " + Alt.getText());
		Alt.sendKeys("Hi, This is Piyush!!!");
		Alt.accept();
		Driver.switchTo().defaultContent();
		System.out.println("The message after accepting is: " + message.getText());
	}

}
