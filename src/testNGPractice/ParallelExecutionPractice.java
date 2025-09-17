package testNGPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class ParallelExecutionPractice {
	
	WebDriver D;
	@Test
	public void facebookLaunch() {
		D = new ChromeDriver();
		D.manage().window().maximize();
		D.get("https://www.facebook.com/");
	}
	@Test
	public void amazonLaunch() {
		D = new EdgeDriver();
		D.manage().window().maximize();
		D.get("https://www.amazon.in/");
	}
	@Test
	public void myntraLaunch() {
		D = new FirefoxDriver();
		D.manage().window().maximize();
		D.get("https://www.myntra.com/");
	}
	@Test
	public void instagramLaunch() {
		D = new ChromeDriver();
		D.manage().window().maximize();
		D.get("https://www.instagram.com/");
	}
	
	

}
