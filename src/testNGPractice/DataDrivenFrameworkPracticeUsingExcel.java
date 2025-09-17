package testNGPractice;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import utilPackage.WebDriverUtil;

public class DataDrivenFrameworkPracticeUsingExcel {
	WebDriver Driver;
	File fileexcel;
	File fileprop;
	Properties prop;
	FileInputStream FISexcel;
	FileInputStream FISprop;
	FileOutputStream FOS;
	XSSFWorkbook WB;
	XSSFSheet Sheet;
	XSSFRow Row;
	XSSFCell Cell;
	
	@BeforeTest
	public void setUp() {
		fileprop = new File(System.getProperty("user.dir")+"\\src\\testNGPractice\\keyDriven.properties");
		fileexcel = new File("H:\\Star Agile\\Training\\Web Driver\\Excel Files\\Registration.xlsx");
		try {
			FISprop = new FileInputStream(fileprop);
			FISexcel = new FileInputStream(fileexcel);
			
			prop = new Properties();
			prop.load(FISprop);
			WB = new XSSFWorkbook(FISexcel);
			Sheet = WB.getSheet("Details");
			
			FISexcel.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
				
		Driver = WebDriverUtil.chooseBrowser("Chrome");
		WebDriverUtil.launchBrowser("https://testautomationpractice.blogspot.com/");
		
	}
	@AfterTest
	public void tearDown() {
		try {
			FOS = new FileOutputStream(fileexcel);
			WB.write(FOS);
			
			WB.close();
			FISprop.close();
			
			FOS.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	@Test
	public void registrationForm() {
		XSSFRow Row0 = Sheet.getRow(0);
		Row = Sheet.getRow(1);
		XSSFRow Row1 = Sheet.getRow(2);
		XSSFRow Row2 = Sheet.getRow(3);
		XSSFRow Row3 = Sheet.getRow(4);
		
		int AllCell = Sheet.getRow(0).getPhysicalNumberOfCells();
		System.out.println("The total number of cell are: " + AllCell);
		if (Row != null) {
		String name = Row.getCell(1).getStringCellValue();
		String email = Row1.getCell(1).getStringCellValue();
		String phone = Row2.getCell(1).getStringCellValue();
		String address = Row3.getCell(1).getStringCellValue();
		
		Cell = Row0.createCell(2);
		Cell.setCellValue("Comments");
		XSSFCell Cell1 = Row.createCell(2);
		Cell1.setCellValue("Just Entered name");
		XSSFCell Cell2 = Row1.createCell(2);
		Cell2.setCellValue("Just Entered email");
		XSSFCell Cell3 = Row2.createCell(2);
		Cell3.setCellValue("Just Entered phone number");
		XSSFCell Cell4 = Row3.createCell(2);
		Cell4.setCellValue("Just Entered address");
		
		
		
		Driver.findElement(By.id(prop.getProperty("nameLocator"))).sendKeys(name);
		Driver.findElement(By.id(prop.getProperty("emailLocator"))).sendKeys(email);
		Driver.findElement(By.id(prop.getProperty("phoneLocator"))).sendKeys(phone);
		Driver.findElement(By.id(prop.getProperty("addressLocator"))).sendKeys(address);
		Driver.findElement(By.id(prop.getProperty("genderLocator"))).click();
		}
	}

}
