package testNGPractice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class LoginFunctionality {
	ExtentSparkReporter Reporter;
	ExtentReports Report;
	ExtentTest test;
	WebDriver Driver;
	String URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	WebDriverWait Wait;
	
  @Test(dataProvider = "dp")
  public void f(String userName, String password) {
	  Wait = new WebDriverWait(Driver, Duration.ofSeconds(20));
	  test = Report.createTest("Test Case 1");
	  
	  try {
		  test.info("Login Page is Open");
		  captureScreenShots("Login Page");
		  Wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys(userName);
		  Wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys(password);
		  Wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']"))).click();
		  
		  String loginPageUrl = Driver.getCurrentUrl();
		  Assert.assertTrue(loginPageUrl.contains("dashboard"), "Test Fail: User is unable to navigate to the Login Page");
		  test.pass("Test Pass: User is able to Login Successfully.").addScreenCaptureFromPath(captureScreenShots("Login_Success"));
		  
	  
	  }catch(AssertionError | Exception e){
		  
		  String screenshotPath = captureScreenShots("Login_Fail");
		  test.fail("Test Fail: User is unable to login" + e.getMessage()).addScreenCaptureFromPath(screenshotPath);
		  throw e;
	  
	  }
	  	  
  }
  @BeforeMethod
  public void beforeMethod() {
	  Reporter = new ExtentSparkReporter(System.getProperty("user.dir") + "\\src\\Reports");
	  Reporter.config().setDocumentTitle("Automation Report");
	  Reporter.config().setReportName("Extent Report");
	  Reporter.config().setTheme(Theme.STANDARD);
	  Reporter.config().setTimeStampFormat("YYYY-MM-DD");
	  
	  Report = new ExtentReports();
	  Report.attachReporter(Reporter);
	  Report.setSystemInfo("Team Name", "QA Team");
	  Report.setSystemInfo("Tester Name", "Piyush Prabha Panda");
	  
	  Driver = new ChromeDriver();
	  Driver.manage().window().maximize();
	  Driver.navigate().to(URL);
	  
  }

  @AfterMethod
  public void afterMethod() {
	  Report.flush();
  }


  @DataProvider
  public Object[][] dp() {
	  Object[][] data = {{"Admin","admin123"}
	  };
	  return data;
  }
  public String captureScreenShots(String screenshotName) {
	  
	  String fileName = System.getProperty("user.dir") + "\\src\\Screenshots\\" + screenshotName + "_" + System.currentTimeMillis() + ".png";
	  
	  File sourceFile = ((TakesScreenshot) Driver).getScreenshotAs(OutputType.FILE);
	  File destinationFile = new File(fileName);
	  
	  try {
		FileHandler.copy(sourceFile, destinationFile);
	} catch (IOException e) {
		e.printStackTrace();
	} 
	  return fileName;
  }
}
