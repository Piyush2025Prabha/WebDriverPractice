import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickPractice {

	public static void main(String[] args) {
		WebDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Actions doubleClickAction = new Actions(Driver);
		Alert Alt; 
		
		WebElement doubleClickElement = Driver.findElement(By.cssSelector("[ondblclick='myFunction()']"));
		
		doubleClickAction.doubleClick(doubleClickElement).perform();
		Alt = Driver.switchTo().alert();
		System.out.println("The alert message is: " + Alt.getText());
		Alt.accept();
		Driver.switchTo().defaultContent();

	}

}
