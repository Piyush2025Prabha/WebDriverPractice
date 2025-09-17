package testNGPractice;

import java.io.File;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderExcelPractice {
	
	  File file;
	  FileOutputStream FOS;
	  XSSFWorkbook WB;
	  XSSFSheet Sheet;
	  XSSFRow Row;
	  XSSFCell Cell;
	  
  @Test(dataProvider = "dp")
  public void f(int slNo, String firstName, String middleName,String lastName,String gender) {
	  
	  
	  System.out.println(slNo + " | " + firstName + " " + middleName + " " + lastName + " | " + gender);
	  
		  
	  }
	 
  @DataProvider(name = "dp")
  public Object [][]dp() {
	  
	  
	  Object[][] data = {
			  				{1,"Piyush","Prabha","Panda","Female"},
			  				{2,"Mrutyunjaya","Kumar","Mohapatra","Male"},
			  				{3,"Atharv"," ","Mohapatra","Male"},
			  				{4,"Pabitra","Mohan","Panda","Male"},
			  				{5,"Joshna","Rani","Panda","Female"}
	  };
	  writeDataToExcel(data);
	 
	return data; 
	  
  }
  public void writeDataToExcel(Object[][] data) {
	  
	  file = new File("H:\\Star Agile\\Training\\Web Driver\\Excel Files\\DataProviderExcel.xlsx");
	  try {
		FOS = new FileOutputStream(file);
		WB = new XSSFWorkbook();
		Sheet = WB.createSheet("Details");
		
		int rowCount = 0;
		  for(Object[] rowdata :data) {
			  XSSFRow row = Sheet.createRow(rowCount++);
	          int colCount = 0;
	          for (Object value : rowdata) {
	              XSSFCell cell = row.createCell(colCount++);
	              cell.setCellValue(value.toString());
	          }  
		  } 
		  WB.write(FOS);
		  
	  }catch (Exception e) {
				e.printStackTrace();
	  
	  }

  	}
}
  
