package Utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

	public static String captureScreenshot(WebDriver driver, String testName) {

		String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

		String folderPath = System.getProperty("user.dir") + "/screenshots/";

		// Create screenshots folder if not exists
		File folder = new File(folderPath);

		if (!folder.exists()) {
			folder.mkdir();	
		}	

		String screenshotPath = folderPath + testName + "_" + timeStamp + ".png";
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);

		File destination = new File(screenshotPath);

		try {

			FileUtils.copyFile(source, destination);

		} catch (IOException e) {

			e.printStackTrace();
		}

		return screenshotPath;
	}
}