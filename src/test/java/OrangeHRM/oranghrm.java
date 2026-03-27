package OrangeHRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class oranghrm {
WebDriver driver=new ChromeDriver();
@Test( priority=0)
public void Login() {
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.name("username")).sendKeys("vaishnavi");
	driver.findElement(By.name("password")).sendKeys("vaishnavi@123");	
}
}
