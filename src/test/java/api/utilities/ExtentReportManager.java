package api.utilities;

import java.text.SimpleDateFormat;
import java.util.Date;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {
	public String reportName;
	public ExtentTest test;
	public ExtentReports extent;
	public  ExtentSparkReporter sparkReporter;

	public void onStart(ITestContext testContext) {
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		reportName ="Test-Report-"+timestamp+".html";

		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"\\reports\\"+reportName);
		sparkReporter.config().setDocumentTitle("RestAssuredAutomationProject");
		sparkReporter.config().setReportName("Go RestAssured API");
		sparkReporter.config().setTheme(Theme.DARK);

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Application", "Go RestAssured API");
		extent.setSystemInfo("user Name", System.getProperty("user.name"));
		extent.setSystemInfo("OS", System.getProperty("os.name"));
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("User", "Sandip");
	}
	public void onTestSuccess(ITestResult result) {
	  test=extent.createTest(result.getName());
	  test.assignCategory(result.getMethod().getGroups());
	  test.createNode(result.getName());
	  test.log(Status.PASS,"Test Passed");
	}
	public void onTestFailure(ITestResult result) {
		  test=extent.createTest(result.getName());
		  test.assignCategory(result.getMethod().getGroups());
		  test.createNode(result.getName());
		  test.log(Status.FAIL,"Test Failed");
		  test.log(Status.FAIL,result.getThrowable().getMessage());
	}
	public void onTestSkipped(ITestResult result) {
		  test=extent.createTest(result.getName());
		  test.assignCategory(result.getMethod().getGroups());
		  test.createNode(result.getName());
		  test.log(Status.SKIP,"Test Skipped");
		  test.log(Status.SKIP,result.getThrowable().getMessage());
	}
	public void onFinish(ITestContext testContext) {
		extent.flush();
	}

}
