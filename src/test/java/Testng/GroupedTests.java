package Testng;

import org.testng.annotations.Test;

public class GroupedTests {

    @Test(groups = {"Smoke", "Regression", "Functional"})
    public void testCase1() {
        System.out.println("Executing Test Case 1 - Groups: Smoke, Regression, Functional");
    }

    @Test(groups = {"Smoke", "Regression"})
    public void testCase2() {
        System.out.println("Executing Test Case 2 - Groups: Smoke, Regression");
    }

    @Test(groups = {"Smoke", "Functional"})
    public void testCase3() {
        System.out.println("Executing Test Case 3 - Groups: Smoke, Functional");
    }

    @Test(groups = {"Regression", "Functional"})
    public void testCase4() {
        System.out.println("Executing Test Case 4 - Groups: Regression, Functional");
    }

    @Test(groups = {"Smoke"})
    public void testCase5() {
        System.out.println("Executing Test Case 5 - Groups: Smoke");
    }

    @Test(groups = {"Regression"})
    public void testCase6() {
        System.out.println("Executing Test Case 6 - Groups: Regression");
    }

    @Test(groups = {"Functional"})
    public void testCase7() {
        System.out.println("Executing Test Case 7 - Groups: Functional");
    }
}