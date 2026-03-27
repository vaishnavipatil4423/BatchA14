package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass1 {

    WebDriver driver;

    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
    }
    public void login() {
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("test123@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("test123");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
    }
    public void logout() {
        driver.findElement(By.linkText("Log out")).click();
    }
    public void closeBrowser() {
        driver.quit();
    }
}