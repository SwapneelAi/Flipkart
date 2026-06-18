package listeners;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.UUID;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import drivers.DriverManager;
import tests.BaseTest;
import utils.ExtentManager;

public class TestListeners implements ITestListener {

	private static final ExtentReports extent = ExtentManager.getInstance();
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	@Override
	public void onTestStart(ITestResult result) {
		test.set(extent.createTest(result.getMethod().getMethodName()));
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.get().log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// Log failure in Extent report
		test.get().log(Status.FAIL, result.getThrowable());
		WebDriver driver = DriverManager.getDriver();

//		if (driver != null) {
//            String screenshot = takeScreenshotAsBase64(driver);
//            test.get().fail("Screenshot attached",
//            MediaEntityBuilder.createScreenCaptureFromBase64String(screenshot).build());
//        }

		if (driver != null) {
			try {
				// Take screenshot
				TakesScreenshot ts = (TakesScreenshot) driver;
				File src = ts.getScreenshotAs(OutputType.FILE);
				// Define screenshot path with unique ID
				String path = System.getProperty("user.dir") + "/test-output/screenshot/" + UUID.randomUUID() + ".png";
				File dest = new File(path);

				// Create folder if it doesn't exist
				dest.getParentFile().mkdirs();

				// Copy screenshot file to destination
				Files.copy(src.toPath(), dest.toPath());

				// Attach screenshot to report
				test.get().addScreenCaptureFromPath(dest.getAbsolutePath());

			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	private String takeScreenshotAsBase64(WebDriver driver) {
		return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
}