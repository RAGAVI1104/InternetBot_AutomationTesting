package listeners;

import base.BaseTest;
import com.aventstack.extentreports.*;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.ExtentManager;
import utilities.ScreenshotUtils;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtentManager.getReportObject();
    ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            BaseTest base = (BaseTest) result.getInstance();

            String path = ScreenshotUtils.takeScreenshot(
                    base.driver,
                    result.getMethod().getMethodName()
            );

            test.get().fail(result.getThrowable());
            test.get().addScreenCaptureFromPath(path);

        } catch (Exception e) {
            System.out.println("Listener failure handling failed: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip("Test Skipped");
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        extent.flush();
    }
}