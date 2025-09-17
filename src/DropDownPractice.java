import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilPackage.WebDriverUtil;

public class DropDownPractice {
	
	static WebDriver Driver;
	static String URL = "https://www.dummyticket.com/dummy-ticket-for-visa-application/";
	
	public static void main(String[] args) throws InterruptedException {
		Driver = WebDriverUtil.chooseBrowser("Chrome");
		WebDriverUtil.launchBrowser(URL);
		WebDriverWait Wait = new WebDriverWait(Driver, Duration.ofSeconds(20));
		Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("travname"))).sendKeys("Piyush Prabha");
		Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("travlastname"))).sendKeys("Panda");
		Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dob"))).click();
		
		WebElement monthDropDown = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ui-datepicker-month")));
		Select S1 = new Select(monthDropDown);
		System.out.println("The selected option is: " + S1.getFirstSelectedOption().getText());
		List<WebElement> Options = S1.getOptions();
		System.out.println("All the months are: ");
		for(WebElement Option : Options) {
			System.out.print(Option.getText() + " ");
		}
		S1.selectByValue("11");
		
		WebElement yearDropDown = Wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".ui-datepicker-year")));
		Select S2 = new Select(yearDropDown);		
		System.out.println("The selected option is: " + S2.getFirstSelectedOption().getText());
		S2.selectByVisibleText("1987");
		
		WebElement daySelector = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ui-datepicker-calendar")));
		daySelector.findElement(By.linkText("13")).click();
		
		WebElement femaleRadioButton = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#sex_2")));
		femaleRadioButton.click();
		System.out.println(femaleRadioButton.isDisplayed());
		System.out.println(femaleRadioButton.isEnabled());
		System.out.println(femaleRadioButton.isSelected());
		
		Wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("addmorepax"))).click();
		Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("select2-addpaxno-container"))).click();
		WebElement option1 = Wait.until(ExpectedConditions
			    .elementToBeClickable(By.xpath("//li[contains(@class,'select2-results__option') and normalize-space(.)='add 3 more passengers (300%)']")));
		option1.click();
		
		
		
		
		
		
		
	}

}
