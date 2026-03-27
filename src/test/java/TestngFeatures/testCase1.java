package TestngFeatures;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.crm.Baseclass.DWSLogin;

public class testCase1 extends DWSLogin{
@Test
 public void tc__001() throws InterruptedException
 {
	preCondition();
	login();
	driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	logout();
	PostCondition();

}
}
