package testNGPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametricExecutionPractice {
	
	WebDriver D;
	@Parameters({"URL"})
	@BeforeTest
	public void launchApplication(String URL) {
		
		D = new ChromeDriver();
		D.manage().window().maximize();
		D.get(URL);	
	}
	@Parameters({"name","email","phone"})
	@Test
	public void enterDetails(String name,String email, String phone) {
		D.findElement(By.id("name")).sendKeys(name);
		D.findElement(By.id("email")).sendKeys(email);
		D.findElement(By.id("phone")).sendKeys(phone);
	}

}
