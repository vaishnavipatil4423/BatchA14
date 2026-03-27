package Listeners;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.crm.Baseclass.DWSLogin;
public class TakeScreenShotWithListener extends DWSLogin implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("onTestStart");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("OnTestScuccess");
		}

	@Override
	public void onTestFailure(ITestResult result) {
	try
	{
		Thread.sleep(1000);
		
	}
	catch(InterruptedException e)
	{
		e.printStackTrace();
	}
	System.out.println("ontestfailure");
	TakesScreenshot ts=(TakesScreenshot)driver;
	String dateTime=LocalDateTime.now().toString().replace(":", "-");
	 File from = ts.getScreenshotAs(OutputType.FILE);
     File to = new File(".src\\com.crm.advanced\\src\\test\\java\\Listerners"+dateTime+".png");
     
     try {
		FileHandler.copy(from, to);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {

    System.out.println("ontestskipped");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("onstart");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("onfinish");
	}


}