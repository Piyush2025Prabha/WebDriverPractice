import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utilPackage.WebDriverUtil;

public class DynamicWebTablePractice {
	static WebDriver Driver;
	static String URL = "https://www.cricbuzz.com/cricket-stats/icc-rankings/men/batting";

	public static void main(String[] args){
		Driver = WebDriverUtil.chooseBrowser("Chrome");
		WebDriverUtil.launchBrowser(URL);
		
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		
		WebElement Heading = Driver.findElement(By.xpath("//h1[normalize-space(text()) =\"ICC Cricket Rankings - Men's Batting\"]"));
		System.out.println("The Page Header is: " + Heading.getText());
		
		System.out.println("The First Header is: ");
		List<WebElement> Header1 = Driver.findElements(By.cssSelector(".cb-nav-bar a"));
		for(WebElement Headr1: Header1) {
			System.out.print(Headr1.getText() + "    ");	
		}
	
		System.out.println();
		System.out.println("The Second Header is: ");
		List<WebElement> Header2 = Driver.findElements(By.cssSelector("[gtm-label='rankings'] a"));
		for(WebElement Headr2 : Header2) {
			System.out.print(Headr2.getText() + "    ");
		}
		
		System.out.println();
		System.out.println("The Third Header is: ");
		List<WebElement> Header3 = Driver.findElements(By.xpath("//*[@id='page-wrapper']/div[3]/div[2]/div/div/div[1]/div[1]/div"));
		for(WebElement Headr3 : Header3) {
			System.out.print(Headr3.getText() + "            ");
		}
		
		System.out.println();
		List<WebElement> tableContent = Driver.findElements(By.cssSelector("[ng-show=\"'batsmen-tests' == act_rank_format\"] div div"));
		for(WebElement Individual : tableContent) {
			System.out.println(Individual.getText());
		}
	}

}
