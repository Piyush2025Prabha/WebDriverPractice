package testNGPractice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utilPackage.WebDriverUtil;

public class ExcelDataProviderPractice {
	File file;
	FileInputStream FIS;
	XSSFWorkbook WB;
	XSSFSheet Sheet;
	XSSFRow Row;
	XSSFCell Cell;
	
	WebDriver Driver;
	String URL = "https://automationexercise.com/login";
  @Test(dataProvider = "dp")
  public void f(String userName, String passWord) {
	  Driver.findElement(By.name("email")).sendKeys(userName);
	  Driver.findElement(By.name("password")).sendKeys(passWord);
	  Driver.findElement(By.xpath("//button[@type='submit'][normalize-space()='Login']")).click();
	  WebElement message =Driver.findElement(By.xpath("//p[contains(text(),'Your email or password is incorrect!')]"));
	  String MSG = message.getText();
	  Assert.assertTrue(MSG.contains("password is incorrect!"), "Test Case is Failed");
	  Driver.navigate().refresh();
  }
  @BeforeMethod
  public void beforeMethod() {
	  	  
	  Driver = WebDriverUtil.chooseBrowser("Chrome");
	  WebDriverUtil.launchBrowser(URL);
  }

  @AfterMethod
  public void afterMethod() {
	  
	  
	  
  }


  @DataProvider
  public Object[][] dp() {
	  
	  file = new File("H:\\Star Agile\\Training\\Web Driver\\Excel Files\\LoginFunctionality1.xlsx");
		 try {
			FIS = new FileInputStream(file);
			WB = new XSSFWorkbook(FIS);
			Sheet = WB.getSheet("Login");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	  
	  int rowCount = Sheet.getPhysicalNumberOfRows();
	  int cellCount = Sheet.getRow(0).getLastCellNum();
	  
	  Object[][] data = new Object[rowCount - 1][cellCount];
	  
	  for(int i = 1;i<rowCount;i++) {
		  for(int j = 0;j<cellCount;j++) {
			  
			  data[i - 1][j] = Sheet.getRow(i).getCell(j).toString();
		  }
	  }
	  
	  try {
			FIS.close();
			WB.close();
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	return data;
	  
    
  }
}
