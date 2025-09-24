package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class CustomListener implements ITestListener {

    private PrintWriter writer;

    public CustomListener() {
        try {
            writer = new PrintWriter(new FileWriter("test-log.txt", true));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        String msg = "[STARTED] Test: " + result.getName();
        System.out.println(msg);
        writer.println(msg);
        writer.flush();
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String msg = "[PASSED] Test: " + result.getName();
        System.out.println(msg);
        writer.println(msg);
        writer.flush();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String msg = "[FAILED] Test: " + result.getName() + " | Reason: " + result.getThrowable();
        System.out.println(msg);
        writer.println(msg);
        writer.flush();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String msg = "[SKIPPED] Test: " + result.getName();
        System.out.println(msg);
        writer.println(msg);
        writer.flush();
    }

    @Override
    public void onStart(ITestContext context) {
        String msg = "[STARTING SUITE] " + context.getName();
        System.out.println(msg);
        writer.println(msg);
        writer.flush();
    }

    @Override
    public void onFinish(ITestContext context) {
        String msg = "[FINISHED SUITE] " + context.getName();
        System.out.println(msg);
        writer.println(msg);
        writer.flush();
        writer.close();
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Not used
    }
}
