package testNGPractice;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import utilPackage.WebDriverUtil;

public class KeyDrivenFrameworkPractice {
	WebDriver Driver;
	File file;
	FileInputStream FIS;
	Properties prop;
	
	@BeforeTest
	public void setup() throws IOException {
		
		file = new File(System.getProperty("user.dir")+"\\src\\testNGPractice\\keyDriven.properties");
		try {
			FIS = new FileInputStream(file);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		prop = new Properties();
		prop.load(FIS);
				
		Driver = WebDriverUtil.chooseBrowser(prop.getProperty("Browser"));
		WebDriverUtil.launchBrowser(prop.getProperty("URL"));
	
	}
	@AfterTest
	public void tearDown() {
		try {
			FIS.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	@Test
	public void dataEntering() {
		Driver.findElement(By.id(prop.getProperty("nameLocator"))).sendKeys(prop.getProperty("name"));
		Driver.findElement(By.id(prop.getProperty("emailLocator"))).sendKeys(prop.getProperty("email"));
		Driver.findElement(By.id(prop.getProperty("phoneLocator"))).sendKeys(prop.getProperty("phone"));
		Driver.findElement(By.id(prop.getProperty("addressLocator"))).sendKeys(prop.getProperty("address"));
		Driver.findElement(By.id(prop.getProperty("genderLocator"))).click();
		
	}

}
