package listeners;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.*;

import utils.ExtentManager;
import utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;

public class TestListener implements ITestListener, ISuiteListener {

    private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> currentTest = new ThreadLocal<>();

    @Override
    public void onStart(ISuite suite) {
        // Suite start
    }

    @Override
    public void onFinish(ISuite suite) {
        // Flush report when suite finishes
        extent.flush();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = getTestName(result);
        ExtentTest test = extent.createTest(testName);
        currentTest.set(test);
        test.info("Test started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        currentTest.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = getTestName(result);
        Throwable throwable = result.getThrowable();
        currentTest.get().fail(throwable);

        // Attempt to get WebDriver from the test instance (BaseTest pattern)
        Object testInstance = result.getInstance();
        try {
            WebDriver driver = null;
            // if your BaseTest has getDriver() method:
            driver = (WebDriver) result.getTestClass().getRealClass()
                    .getMethod("getDriver")
                    .invoke(testInstance);

            String screenshotPath = ScreenshotUtil.takeScreenshot(driver, testName);
            if (screenshotPath != null) {
                // attach screenshot to report
                currentTest.get().addScreenCaptureFromPath(screenshotPath);
            }
        } catch (Exception e) {
            // If reflection fails or getDriver doesn't exist, just log
            currentTest.get().info("Failed to capture screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        currentTest.get().skip("Test skipped");
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // optional
    }

    private String getTestName(ITestResult result) {
        return result.getMethod().getMethodName();
    }
}