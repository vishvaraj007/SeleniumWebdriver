package Listeners;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class MyListener implements ITestListener {

	private ExtentReports extent;
	private ExtentTest test;

	@Override
	public void onStart(ITestContext context) {

		String timeStamp = new SimpleDateFormat("dd-MM-yyyy_HHmmss").format(new Date());
		String reportPath = "Reports/ExtentSparkReport_" + timeStamp + ".html";

		ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
		spark.config().setReportName("Selenium Test Report");
		spark.config().setDocumentTitle("Automation Execution Report");

		extent = new ExtentReports();
		extent.attachReporter(spark);
		extent.setSystemInfo("Tester", "Vishvaraj");
		extent.setSystemInfo("Environment", "QA");
	}

	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.pass("Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test.fail("Test Failed");
		test.fail(result.getThrowable());

		// Optional: capture screenshot path if available
		// test.addScreenCaptureFromPath("screenshots/" + result.getName() + ".png");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.skip("Test Skipped");
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
}