package OrangeHRM;

	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;
	public class Task1 {
		@Test
		public void Admin() throws Exception {
			WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	        driver.findElement(By.xpath("//div//input[@placeholder='Username']")).sendKeys("Admin");
	        driver.findElement(By.xpath("//div//input[@placeholder='Password']")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//span[text()='Admin']")).click();
	        Thread.sleep(5000);
	        //driver.close();
		}
	}