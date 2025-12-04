package rubcobasepkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class RubcoBaseclass {
	public static WebDriver driver;
	 public static ExtentSparkReporter reporter;//set path and configuration
    public  static	ExtentReports extent;//generate report
	 public static ExtentTest test;//log prepare
	 protected String url="https://www.rubcogroup.com/";
	
		@BeforeTest
		public void browserlauch() {
		reporter=new ExtentSparkReporter(".//Reports\\swag.html");//set path
		reporter.config().setDocumentTitle("Automation report");
		reporter.config().setReportName("Functional test");
		reporter.config().setTheme(Theme.DARK);
		
		
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "local host");
		extent.setSystemInfo("os", "windows11");
		extent.setSystemInfo("testername", "abc");
		extent.setSystemInfo("browsername", "chrome");
		driver=new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		}

	@AfterMethod
	public void browserclose(ITestResult result) throws IOException {
		if(result.getStatus()==ITestResult.FAILURE) {
			test.log(Status.FAIL, "test case failes is"+result.getName());
			test.log(Status.FAIL, "test case failed is "+result.getThrowable());
			
			String screenshotpath=screenshotMethod(driver,result.getName());
			test.addScreenCaptureFromPath(screenshotpath);
			
		}
		else if(result.getStatus()==ITestResult.SKIP) {
			test.log(Status.SKIP, "test case skipped is "+result.getName() );
		}
		else if (result.getStatus()==ITestResult.SUCCESS) {
			test.log(Status.PASS, "test case passed is "+result.getName());
		}
			
		
	}
	public static String screenshotMethod(WebDriver driver ,String screenshotname) throws IOException {
		// TODO Auto-generated method stub
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destination=".//Reports//screenshot//"+screenshotname+".png";
		File dest=new File(destination);
		dest.getParentFile().mkdirs();//create directory if missing
		FileHandler.copy(src, dest);
		return dest.getAbsolutePath();
		
		
	}
	@AfterTest
	public void teardown() {
		extent.flush();
	}

}
