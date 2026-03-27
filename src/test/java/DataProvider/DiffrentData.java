package DataProvider;

import org.testng.annotations.DataProvider;

public class DiffrentData {
@DataProvider (name="dwslogin")
public Object [][] sender()
{
Object[][]obj=new Object[3][2];
obj[0][0]="admin@gmail.com";
obj[0][1]="admin01";
obj[1][0]="admin2@gmail.com";
obj[1][1]="admin02";
obj[2][0]="admin@gmail.com";
obj[2][1]="admin03";
return obj;
}
@Test (dataProvider="dwslogin")

public void reciver(string username,string password)
webdriver driver=new Chromedriver 






	
	
	
}
