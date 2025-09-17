package testNGPractice;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class GroupingPractice {
	
	static WebDriver Driver;
	
	@BeforeTest(alwaysRun = true)
	public void beforeTest() {
	
		System.out.println("Before Test");
	}
	@BeforeMethod(alwaysRun = true)
	public void beforeMethod() {
	
		System.out.println("Before Method");
	}
	@BeforeClass(alwaysRun = true)
	public void beforeClass() {
	
		System.out.println("Before Class");
	}
	@BeforeSuite(alwaysRun = true)
	public void beforeSuite() {
	
		System.out.println("Before Suite");
	}
	
	@AfterTest(alwaysRun = true)
	public void afterTest() {
	
		System.out.println("After Test");
	}
	@AfterMethod(alwaysRun = true)
	public void afterMethod() {
	
		System.out.println("After Method");
	}
	@AfterClass(alwaysRun = true)
	public void afterClass() {
	
		System.out.println("After Class");
	}
	@AfterSuite(alwaysRun = true)
	public void afterSuite() {
	
		System.out.println("After Suite");
	}
	@Test(priority = 1, dependsOnMethods = "print0",groups = "A")
	public void print1() {
		
		System.out.println("This is Test Case 1");
	}
	@Test(priority = 2,groups = "A")
	public void print2() {
		
		System.out.println("This is Test Case 2");
	}
	@Test(priority = 3,groups = "B")
	public void print3() {
	
		System.out.println("This is Test Case 3");
	}
	@Test(priority = 4,groups = "C")
	public void print4() {
	
		System.out.println("This is Test Case 4");
	}
	@Test(priority = 5,groups = "B")
	public void print5() {
	
		System.out.println("This is Test Case 5");
	}
	@Test(priority = 6,groups = "C",enabled = false)
	public void print6() {
	
		System.out.println("This is Test Case 6");
	}
	@Test(priority = 7,groups = "C")
	public void print7() {
	
		System.out.println("This is Test Case 7");
	}
	@Test(priority = 1,groups = "A")
	public void print0() {
	
		System.out.println("This is Test Case 0");
	}
	

}
