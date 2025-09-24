package Testng;

import listeners.CustomListener;
import listeners.RetryFailedTests;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(CustomListener.class)
public class RetryTestDemo {

    private static boolean firstAttemptForTest3 = true;

    @Test
    public void test1_pass() {
        System.out.println("Executing Test 1 - Should Pass");
        Assert.assertTrue(true);
    }

    @Test(retryAnalyzer = RetryFailedTests.class)
    public void test2_fail() {
        System.out.println("Executing Test 2 - Should Fail");
        Assert.assertTrue(false, "Intentional Failure for Test 2");
    }

    @Test(retryAnalyzer = RetryFailedTests.class)
    public void test3_passOnRetry() {
        System.out.println("Executing Test 3 - Pass on Retry");
        if (firstAttemptForTest3) {
            firstAttemptForTest3 = false; // Fail first attempt
            Assert.fail("Failing first attempt intentionally");
        } else {
            Assert.assertTrue(true, "Passing on retry");
        }
    }
}