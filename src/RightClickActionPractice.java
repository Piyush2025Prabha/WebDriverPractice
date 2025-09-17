import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class RightClickActionPractice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Alert alt;
		Actions rightClick = new Actions(Driver);
		
		WebElement Button1 = Driver.findElement(By.xpath("//span[normalize-space(.)='right click me']"));
		rightClick.contextClick(Button1).build().perform();
		System.out.println("The list of options are: ");
		int i = 1;
		List<WebElement> options = Driver.findElements(By.cssSelector(".context-menu-list li"));
		for(WebElement option:options) {
			
			System.out.println(i + ": " + option.getText());
			i++;
			option.click();
			
			Thread.sleep(1000);
			alt = Driver.switchTo().alert();
			System.out.println("The alert " + i + " message is: " + alt.getText());
			alt.accept();
			Thread.sleep(1000);
			rightClick.contextClick(Button1).build().perform();
			
		}
		
		
		
		
	}

}
