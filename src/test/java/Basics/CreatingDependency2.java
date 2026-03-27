package Basics;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CreatingDependency2 {
	@Test(timeOut=1000)
	public void createAccount() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.mumbaiindians.com");
		Thread.sleep(2000);
		driver.close();	
		fail("Account is not created.......");
	}

@Test (dependsOnMethods="createAccount")
public void updateaccount() {
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
driver.get("https://www.chennaisuperkings.com/");
driver.close();
}

@Test (dependsOnMethods={"createAccount","updateaccount"})
public void deleteaccount() {
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
driver.get("https://www.royalchallengers.com/");
driver.close();

}
}
