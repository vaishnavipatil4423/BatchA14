
	package DataProvider;

	import java.io.FileInputStream;
	import java.io.IOException;

	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

	import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;

	public class PrimeNo {

	@DataProvider(name="numbers")
	public Object[][] getData() throws IOException
	{
	    FileInputStream fis = new FileInputStream("C:\\\\Users\\\\vaish\\\\OneDrive\\\\Desktop\\\\odd&even(1).xlsx");
	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sh = wb.getSheet("Sheet1");

	    int rows = sh.getPhysicalNumberOfRows();

	    Object[][] data = new Object[rows][1];

	    for(int i=0;i<rows;i++)
	    {
	        data[i][0] = (int)sh.getRow(i).getCell(0).getNumericCellValue();
	    }

	    return data;
	}

	@Test(dataProvider="numbers")
	public void checkNumber(int num)
	{
	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();

	    System.out.println("Number : " + num);

	    // Even or Odd
	    if(num % 2 == 0)
	    {
	        System.out.println(num + " is Even");
	    }
	    else
	    {
	        System.out.println(num + " is Odd");
	    }

	    // Prime check
	    int count = 0;

	    for(int i=1;i<=num;i++)
	    {
	        if(num % i == 0)
	        {
	            count++;
	        }
	    }

	    if(count == 2)
	    {
	        System.out.println(num + " is Prime");
	    }
	    else
	    {
	        System.out.println(num + " is Not Prime");
	    }

	    driver.quit();
	}

	}

