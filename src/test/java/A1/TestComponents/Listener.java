package A1.TestComponents;



import org.testng.ITestListener;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import A1.Resources.ExtentReporterNG;


public class Listener extends Basetest implements ITestListener {
	ExtentTest test;
	ExtentReports extent=ExtentReporterNG.getReportObject();
	ThreadLocal<ExtentTest> extentTest=new ThreadLocal<ExtentTest>();
	@Override
	public void onTestStart(ITestResult result)
	{
		test=extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);	
		}
	@Override
	public void onTestSuccess(ITestResult result) {
		    // not implemented
		extentTest.get().log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
	//	extentTest.get().fail(result.getThrowable());
		extentTest.get().fail(result.getThrowable());
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e1) {
			 //TODO Auto-generated catch block
			e1.printStackTrace();
		}
		String filePath=null;
		try {
			filePath=getScreenshot(result.getMethod().getMethodName(),driver);
			
		}catch (IOException e)
		{
			e.printStackTrace();
		}
		extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
	}
	
/*	@Override
	public void onTestFailure(ITestResult result) {
		    // not implemented
		
		test.fail(result.getThrowable());
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e1) {
			 //TODO Auto-generated catch block
			e1.printStackTrace();
		}
		//String filePath = null;
		//filePath = getScreenshot(result.getMethod().getMethodName(),driver);
		//test.addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
		
		//if (driver != null) {
            String filePath = null;
			try {
				filePath = getScreenshot(result.getMethod().getMethodName());
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            System.out.println(filePath);
            if (filePath != null) {
                test.addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
            } else {
                System.out.println("Failed to capture screenshot for: " + result.getMethod().getMethodName());
            }
		//}

	}
	*/
	@Override
	public void onTestSkipped(ITestResult result) {
		    // not implemented
	}
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		    // not implemented
	}
	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		    onTestFailure(result);
	}
	@Override
	public void onStart(ITestContext context) {
		    // not implemented
	}
	@Override
	public void onFinish(ITestContext context) {
		    // not implemented
		extent.flush();
	}
	
}

