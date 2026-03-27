
	package Pom;
	import static org.testng.Assert.assertTrue;
	import java.time.Duration;
	import java.util.List;
	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.testng.annotations.Test;

	public class OrangeHRMCreateAdminSystemTesting {
		@Test
		public void main() throws InterruptedException {
			
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			//login
			driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
			driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
			driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();	
			
			//admin click
			driver.findElement(By.xpath("(//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'])[1]")).click();
			//+add click
			driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
			
			//Action class to perform for advance user interactions
			Actions act = new Actions(driver);
			//user role
			driver.findElement(By.xpath("(//div[@tabindex='0'])[1]")).click();
			act.keyDown(Keys.ARROW_DOWN).perform();
			act.keyDown(Keys.ENTER).perform();
			
			//status
			driver.findElement(By.xpath("(//div[@tabindex='0'])[2]")).click();
			act.keyDown(Keys.ARROW_DOWN).perform();
			act.keyDown(Keys.ENTER).perform();
			
			driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("John");
			Thread.sleep(10000);
			act.keyDown(Keys.ARROW_DOWN).perform();
			act.keyDown(Keys.ENTER).perform();
			
			//Dynamic name for username
			String name = "sanket"+(int)(Math.random()*1000);
				
			//username
			WebElement username = driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
			username.sendKeys(name);
			Thread.sleep(5000);
			
			//password
			driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("Sanket@123");
			Thread.sleep(2000);
			
			//confirm password
			driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Sanket@123");
			
			//submit
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			Thread.sleep(15000);
			
			// To validate the user is present or not  
			// if present means our system test is pass 
			List<WebElement> users = driver.findElements(By.xpath("//div[text()='"+ name +"']"));
			assertTrue(users.size() > 0, "User not found in table");
		 }
		
		
	}

