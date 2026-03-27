package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class DataProviderAndDDT2 {
@DataProvider(name="deslogin")
public Object[][]sender() throws EncryptedDocumentException, IOException {
	Object[][]obj=new Object [3][2];
	FileInputStream fis=new FileInputStream("D:\\\\selenium\\\\dwsLogin.xlsx");
	Workbook wb= WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet("sheet1");
	int row=sh.getphysicalNumberOfRows();
	int colom=sh.getRow(0).getPhysicalNumberOfCells();
	System.out.println(rows+colom);

}
