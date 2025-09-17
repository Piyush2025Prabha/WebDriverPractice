import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utilPackage.WebDriverUtil;

public class LocatorsPractice {
		
	static WebDriver Driver;
	public static void main(String[] args) {
		Driver = WebDriverUtil.chooseBrowser("Chrome");
		WebDriverUtil.launchBrowser("https://testautomationpractice.blogspot.com/");
		Driver.findElement(By.id("name")).sendKeys("Piyush Prabha Panda");
		Driver.findElement(By.cssSelector("#email")).sendKeys("piyushprabha@outlook.com");
		Driver.findElement(By.cssSelector("input[placeholder='Enter Phone']")).sendKeys("8961281829");
		Driver.findElement(By.xpath("//textarea[@id='textarea']")).sendKeys("Flat No - 2D, Vahe Imperial Garden, Bengaluru - 560087");
		WebElement radioButtonMale = Driver.findElement(By.xpath("//input[@id='male']"));
		System.out.println("Before Selecting Male");
		System.out.println(radioButtonMale.isDisplayed());
		System.out.println(radioButtonMale.isEnabled());
		System.out.println(radioButtonMale.isSelected());
		if(! radioButtonMale.isSelected()) {
			radioButtonMale.click();
		}
		System.out.println("After Selecting Male");
		System.out.println(radioButtonMale.isDisplayed());
		System.out.println(radioButtonMale.isEnabled());
		System.out.println(radioButtonMale.isSelected());
		WebElement radioButtonFemale = Driver.findElement(By.xpath("//input[@id='female']"));
		System.out.println("Before Selecting Female");
		System.out.println(radioButtonFemale.isDisplayed());
		System.out.println(radioButtonFemale.isEnabled());
		System.out.println(radioButtonFemale.isSelected());
		if(radioButtonMale.isSelected()) {
			radioButtonFemale.click();
		}
		System.out.println("After Selecting Female");
		System.out.println(radioButtonFemale.isDisplayed());
		System.out.println(radioButtonFemale.isEnabled());
		System.out.println(radioButtonFemale.isSelected());
		
		
		
		}
		

}
