package Pom;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class login2 {

		@FindBy(name="username")
		public WebElement username;
		
		@FindBy(css ="input[type='password']")
		public WebElement password;
		
		@FindBy(xpath ="//button[@type='submit']")
		public WebElement login_button;
		
		public login2(WebDriver driver) {
			
			PageFactory.initElements(driver, this);
		}
		
	}

