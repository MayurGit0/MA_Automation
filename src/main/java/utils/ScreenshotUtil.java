package utils;

import java.io.File;
import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;

public class ScreenshotUtil {

	public static String captureScreenshot(WebDriver driver, String testName) {
	    try {
	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File src = ts.getScreenshotAs(OutputType.FILE);

	        String path = System.getProperty("user.dir") + "/screenshots/" + testName + ".png";

	        File dest = new File(path);
	        FileUtils.copyFile(src, dest);

	        return path; // ✅ IMPORTANT

	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}
}