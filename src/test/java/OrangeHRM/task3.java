package OrangeHRM;
	import java.time.Duration;
	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.testng.annotations.Test;
	public class task3{
		@Test
		public void main() throws InterruptedException
		{    WebDriver driver=new ChromeDriver();
			   driver.manage().window().maximize();
			   driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			  driver.findElement(By.xpath("//div//input[@placeholder='Username']")).sendKeys("Admin");
			  driver.findElement(By.xpath("//div//input[@placeholder='Password']")).sendKeys("admin123");
			  driver.findElement(By.xpath("//button[@type='submit']")).click();
			driver.findElement(By.xpath("//span[text()='Admin']")).click();	
			Thread.sleep(4000); 
			driver.findElement(By.cssSelector(".oxd-icon.bi-plus.oxd-button-icon")).click();
			Thread.sleep(3000);
			 WebElement admin = driver.findElement(By.xpath("//div[@class='oxd-select-text--after']"));
			Thread.sleep(1000);
			admin.click();
			Thread.sleep(1000);
			Actions act = new Actions(driver);
			act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("Test");
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[@class='oxd-select-text--after'])[2]")).click();
			Thread.sleep(1000);
			act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
			Thread.sleep(1000);	
		}
	}
