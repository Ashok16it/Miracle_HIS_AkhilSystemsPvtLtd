package Utilities;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Base.Miracle_HIS.BaseTest;

public class ListenerClass extends BaseTest implements ITestListener{

    private static ExtentReports extent = ExtentManager.setupReport();
    ExtentTest parentNode;
    ExtentTest childNode;

    WebDriver driver;
    
    @Override
    public void onStart(ITestContext context) {

        System.out.println("========================================");	
        System.out.println("TEST SUITE STARTED : " + context.getName());
        System.out.println("========================================");

        parentNode = extent.createTest(context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        System.out.println("TEST STARTED : " + testName);

        childNode = parentNode.createNode(testName);

        childNode.log(Status.INFO,
                "Execution Started for Test Case : " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        System.out.println("TEST PASSED : " + testName);

        childNode.log(Status.PASS,
                "Test Case Passed Successfully");

        attachScreenshot(result, "PASS");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        System.out.println("TEST FAILED : " + testName);

        childNode.log(Status.FAIL,
                "Test Case Failed");

        childNode.fail(result.getThrowable());

        attachScreenshot(result, "FAIL");
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        System.out.println("TEST SKIPPED : " + testName);

        childNode.log(Status.SKIP,
                "Test Case Skipped");

        if (result.getThrowable() != null) {
            childNode.skip(result.getThrowable());
        }

        attachScreenshot(result, "SKIP");
    }

    private void attachScreenshot(ITestResult result, String status) {

        try {

            Object currentClass = result.getInstance();

            driver = ((BaseTest) currentClass).driver;

            String screenshotName =
                    result.getMethod().getMethodName()
                            + "_" + status
                            + "_" + System.currentTimeMillis();

            String screenshotPath =
                    ScreenshotUtil.captureScreenshot(driver, screenshotName);

            childNode.addScreenCaptureFromPath(screenshotPath);

            childNode.log(Status.INFO,
                    "Screenshot Attached : " + screenshotName);

            System.out.println("SCREENSHOT ATTACHED : " + screenshotPath);

        } catch (Exception e) {

            System.out.println("SCREENSHOT CAPTURE FAILED");

            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(ITestContext context) {

        System.out.println("========================================");
        System.out.println("TEST SUITE FINISHED : " + context.getName());
        System.out.println("========================================");

        extent.flush();
    }
}