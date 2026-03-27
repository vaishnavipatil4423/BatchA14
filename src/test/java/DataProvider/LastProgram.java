package DataProvider;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class LastProgram {
	@Test
	public void wordOperations() throws Exception {

	    FileInputStream fis = new FileInputStream("C:\\Users\\vaish\\OneDrive\\Desktop\\string1.xlsx");

	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sh = wb.getSheet("Sheet1");

	    int row = sh.getPhysicalNumberOfRows();
	    int col = sh.getRow(0).getPhysicalNumberOfCells();

	    for (int i = 0; i < row; i++) {
	        for (int j = 0; j < col; j++) {

	            String name = sh.getRow(i).getCell(j).getStringCellValue();
	            System.out.println("Word: " + name);

	         
	            String reverse = new StringBuilder(name).reverse().toString();
	            System.out.println("Reverse: " + reverse);

	         
	            System.out.println("Character Count:");
	            name = name.toLowerCase();

	            for (int k = 0; k < name.length(); k++) {

	                char ch = name.charAt(k);
	                int count = 0;

	                for (int m = 0; m < name.length(); m++) {
	                    if (name.charAt(m) == ch) {
	                        count++;
	                    }
	                }

	                if (name.indexOf(ch) == k) {
	                    System.out.println(ch + " = " + count);
	                }
	            }
	            
	            String result = "";

	            for (int k = 0; k < name.length(); k++) {

	                char ch = name.charAt(k);

	                if (result.indexOf(ch) == -1) {
	                    result = result + ch;
	                }
	            }

	            System.out.println("After removing duplicates: " + result);
	        }
	    }

	    wb.close();
	}
}
