package utilPackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtil {
	
	static WebDriver Driver;
	static WebDriverWait Wait;
	
	public static void explicitWaitInit(int timeout) {
        Driver = WebDriverUtil.Driver;
        Wait = new WebDriverWait(Driver, Duration.ofSeconds(timeout));
    }
	
	// Wait for element to be visible
    public static WebElement waitForVisibility(By locator) {
        return Wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public static List<WebElement> waitForMultiVisibility(By locator) {
        return Wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    // Wait for element to be clickable
    public static WebElement waitForClickable(By locator) {
        return Wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Wait for alert to appear
    public static Alert waitForAlert() {
        return Wait.until(ExpectedConditions.alertIsPresent());
    }

    // Wait for title to contain text
    public static boolean waitForTitle(String title) {
        return Wait.until(ExpectedConditions.titleContains(title));
    }

    // Wait for element text to be present
    public static boolean waitForText(By locator, String text) {
        return Wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
	
    }
}
