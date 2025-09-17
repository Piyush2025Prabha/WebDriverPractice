import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeMethods {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.get("https://www.amazon.in/");
		
		WebElement Button = Driver.findElement(By.xpath("//button[@type='submit']"));
		System.out.println("The button Text is: " + Button.getText());
		Button.click();
		System.out.println("The Title of the page is: " + Driver.getTitle());
		System.out.println("The current URL of the page is: " + Driver.getCurrentUrl());
		Driver.findElement(By.linkText("Bestsellers")).click();
		System.out.println("The title of the Bestseller Page is: " + Driver.getTitle());
		Driver.navigate().back();
		Driver.findElement(By.partialLinkText("Customer S")).click();
		System.out.println("The title of the Customer Service is: " + Driver.getTitle());
		Driver.navigate().back();
		Thread.sleep(5000);
		Driver.findElement(By.xpath("//span[@class= 'a-truncate']//span[text() = 'Explore all'][2]")).click();
		
	}
	
	
	

}
