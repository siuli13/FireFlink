package com.flipkart.listenersUtility;

import org.openqa.selenium.OutputType;

import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.flipkart.BaseClassUtility.BaseClass;
import com.flipkart.Generic.JavaUtility.JavaUtility;

public class ListenersImplementationClass implements ITestListener, ISuiteListener {

	public ExtentReports report;
	public ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		// every @Tets annotated method
		String tcName = result.getMethod().getMethodName();

		test = report.createTest(tcName);
		test.log(Status.INFO, "==========Execution of test case " + tcName + " is Started==========");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String tcName = result.getMethod().getMethodName();

		test.log(Status.PASS,"==========Test case " + tcName + " is SUCCESS==========");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		JavaUtility jutil = new JavaUtility();

		String time = jutil.getSystemDateAndTimeForSS();

		String tcName = result.getMethod().getMethodName();
		test = report.createTest(tcName);
		TakesScreenshot tks = (TakesScreenshot)

		BaseClass.sDriver;
		String temp = tks.getScreenshotAs(OutputType.BASE64);

		test.addScreenCaptureFromBase64String(temp, tcName + "_" + time);

		test.log(Status.FAIL, "=========Test casem" + tcName + " is FAILURE==========");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String tcName = result.getMethod().getMethodName();

		test.log(Status.SKIP, "==========Test case" + tcName + " is SKIPPED==========");
	}

	@Override
	public void onStart(ISuite suite) {
		

		JavaUtility jutil = new JavaUtility();
		String time = jutil.getSystemDateAndTimeForSS();
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReports/Report_" + time + ".html");

		spark.config().setDocumentTitle("Flipkart");
		spark.config().setReportName("FlipkartE-CommReport");

		spark.config().setTheme(Theme.STANDARD);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows 11");
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("Author", "Siuli");
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();// to do backup flush will save
	}

}
