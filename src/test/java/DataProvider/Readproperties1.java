package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Readproperties1 {
public static RemoteWebDriver  driver;
@Test

public void login()throws InterruptedException, IOException{
Properties prop=new Properties();
FileInputStream fis=new FileInputStream("\\src\\test\\resources");
prop.load(fis);
String browser=prop.getProperty("browser");
String url=prop.getProperty("url");
String username=prop.getProperty("username");
String password=prop.getProperty("passwpord");
if(browser.equalsIgnoreCase("chrome"));
driver=new ChromeDriver();
}
else if(browser.equalsIgnorecase("edge"));
driver=new edgedriver();
else if(browser.equalsIgnorecase("firefox"));
driver=new firefoxdriver();
}
else {
	driver=new ChromeDriver()
}

}
