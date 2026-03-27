package Dashboard;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Dashboard {
@Test

public void main () {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
	driver.get("");
    driver.close();
    System.out.println("I am main1");
    fail();
    
}

@Test(priority=0)
public void main1 () {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
	driver.get("https://www.chennaisuperkings.com");
    driver.close();
    System.out.println("I am main1");
    fail();    
}

@Test(priority=1)
public void main2 () {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
	driver.get("https://www.mumbaiindians.com/");
    driver.close();
    System.out.println("I am main1");
    fail();    
}

@Test(priority=2)
public void main3() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
	driver.get("https://www.royalchallengers.com/");
    driver.close();
    System.out.println("I am main1");
    fail();    
}
}





















