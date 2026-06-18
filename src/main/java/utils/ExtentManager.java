package utils;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
	private static ExtentReports extent;

	public static ExtentReports getInstance() {
		if (extent == null) {
			String timestamp = new SimpleDateFormat("yy-MM-dd_HH-mm-ss").format(new Date());
			String folderPath = "test-output/ExtentReport_" + timestamp;
			String reportPath = folderPath + "/ExtentReport.html";

			// Initialize Spark Reporter with HTML report path
			ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

			// Create ExtentReports object and attach the reporter
			extent = new ExtentReports();
			extent.attachReporter(sparkReporter);

			// Configure report appearance
			sparkReporter.config().setReportName("Automation Test Report");
			sparkReporter.config().setDocumentTitle("Execution Report");

			// Add system/environment info to the report (optional)
			extent.setSystemInfo("Tester", "Swapneel");
			extent.setSystemInfo("OS", System.getProperty("os.name"));
			extent.setSystemInfo("Browser", "Chrome");
		}
		return extent;
	}
}
