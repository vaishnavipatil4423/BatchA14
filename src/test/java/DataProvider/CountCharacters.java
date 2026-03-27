package DataProvider;
	import java.io.FileInputStream;
	import java.io.IOException;

	import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;

	import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;

	public class CountCharacters {

	@DataProvider(name="stringdata")
	public Object[][] sender() throws EncryptedDocumentException, IOException
	{
	    FileInputStream fis = new FileInputStream("C:\\Users\\vaish\\OneDrive\\Desktop\\string1.xlsx");
	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sh = wb.getSheet("Sheet1");
	    int rows = sh.getPhysicalNumberOfRows();
	    Object[][] data = new Object[rows][1];
	    for(int i=0;i<rows;i++)
	    {
	     data[i][0] = sh.getRow(i).getCell(0).toString();
	    }
	    return data;
	}
	@Test(dataProvider="stringdata")
	public void countCharacters(String str)
	{
	    System.out.println("Original String : " + str);
	    for(int i=0;i<str.length();i++)
	    {
	        int count = 0;
	        for(int j=0;j<str.length();j++)
	        {
	            if(str.charAt(i) == str.charAt(j))
	            {
	                count++;
	            }
	        }
	        System.out.println(str.charAt(i) + " = " + count);
	    }
	    System.out.println("---------------------------");
	}
	}


	
	