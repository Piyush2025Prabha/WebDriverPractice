package testNGPractice;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportPractice {
	ExtentReports Report;
	ExtentTest test;
	
  @Test(dataProvider = "dp")
  public void f(String slNo,String name,String age,String designation) {
	  test = Report.createTest("Test Case 1");
	  test.info("The test case has started");
	  System.out.println(slNo + " | " + name + " | " + age + " | "+ designation);
	  test.pass("The Test Case is Passed");
	  
	  
  }

  @DataProvider
  public Object[][] dp() {
    Object[][] data = {
    		
    		{"a","Piyush","35","QA"},
    		{"b","MJ","37","ProdM"},
    		{"c","Atharv","4","Child"},
    		{"d","Joshna","61","GrandMaa"}
    		
    };
    
    return data;
  }
  @BeforeTest
  public void generateReport() {
	  
	  ExtentSparkReporter html = new ExtentSparkReporter(System.getProperty("user.dir") + "\\src\\Reports\\ExtentReport.html");
	  html.config().setReportName("Report1");
	  html.config().setTheme(Theme.DARK);
	  html.config().setDocumentTitle("Automation Practice");
	  html.config().setTimeStampFormat("mm-dd-yyyy");
	  
	  Report = new ExtentReports();
	  Report.attachReporter(html);
	  Report.setSystemInfo("Tester Name", "Piyush Prabha Panda");  
  }
  @AfterMethod
  public void tearDown() {
	  
	  Report.flush(); 
  }
  
  
}
