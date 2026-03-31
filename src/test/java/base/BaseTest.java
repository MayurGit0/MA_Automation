package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;
import utils.ExtentManager;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import utils.ScreenshotUtil;

import java.lang.reflect.Method;

//For Extend Report
import com.aventstack.extentreports.*;

public class BaseTest {

//	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
//	public static WebDriver driver;

	//Parallel Thread Execution
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static WebDriver getDriver() {
	    return driver.get();
	}

	// For Extend Report
	public static ExtentReports extent;
	public static ExtentTest test;

	ConfigReader config = new ConfigReader();

	@BeforeSuite
	public void setupReport() {
		extent = ExtentManager.getReportInstance();
	}

	@BeforeMethod
	public void setup(Method method) {

		String browser = config.getProperty("browser");

		if (browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver.set(new ChromeDriver());
		}

		getDriver().manage().window().maximize();
	    getDriver().get(config.getProperty("url"));

		test = extent.createTest(method.getName());
	}

	@AfterMethod
	public void teardown(ITestResult result) {

//		if (result.getStatus() == ITestResult.FAILURE) {
//
//		    String path = ScreenshotUtil.captureScreenshot(getDriver(), result.getName());
//
//		    test.fail("Test Failed");
//		    test.addScreenCaptureFromPath(path); // ✅ attach screenshot
//		} else if (result.getStatus() == ITestResult.SUCCESS) {
//	        test.pass("Test Passed");
//	    }

		if (result.getStatus() == ITestResult.FAILURE) {

			String path = ScreenshotUtil.captureScreenshot(getDriver(), result.getName());

			test.fail("Test Failed");
			test.addScreenCaptureFromPath(path);

		} else if (result.getStatus() == ITestResult.SUCCESS) {

			test.pass("Test Passed");
		}

	    getDriver().quit();
	}
	
	@AfterSuite public void endReport() { extent.flush(); } 

	
}

