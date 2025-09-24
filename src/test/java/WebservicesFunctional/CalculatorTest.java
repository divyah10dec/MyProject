package WebservicesFunctional;

import com.example.Calculator;
import org.testng.Assert;
import org.testng.annotations.*;

public class CalculatorTest {

    Calculator calc;

    @BeforeClass
    public void beforeClass() {
        System.out.println("Starting Calculator Tests...");
    }

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        calc = new Calculator();
    }

    @AfterMethod
    public void tearDown() {
        calc = null;
    }

    @AfterClass
    public void afterClass() {
        System.out.println("All tests completed.");
    }

    //Positive cases
    @Test(groups = {"sanity", "positive"})
    public void testAddition() {
        Assert.assertEquals(calc.add(2, 3), 5);
    }

    @Test(groups = {"sanity", "positive"})
    public void testSubtraction() {
        Assert.assertEquals(calc.subtract(10, 5), 5);
    }

    @Test(groups = "sanity")
    public void testMultiplication() {
        Assert.assertEquals(calc.multiply(4, 3), 12);
    }

    @Test(groups = "sanity")
    public void testDivision() {
        Assert.assertEquals(calc.divide(20, 4), 5);
    }

    @Test
    public void testSqrt() {
        Assert.assertEquals(calc.sqrt(16), 4.0);
    }

    //Negative cases
    @Test(groups = {"negative"}, expectedExceptions = ArithmeticException.class)
    public void testDivideByZero() {
        calc.divide(10, 0);
    }

    @Test(groups = {"negative"}, expectedExceptions = IllegalArgumentException.class)
    public void testSqrtNegative() {
        calc.sqrt(-9);
    }

    @Test(groups = {"negative"})
    public void testAdditionBug() {
        Assert.assertNotEquals(calc.add(2, 2), 5, "Bug found in addition logic");
    }

    @Test(groups = {"negative"})
    public void testSubtractionNegative() {
        Assert.assertEquals(calc.subtract(5, 10), -5);
    }

    @Test(groups = {"negative"})
    public void testMultiplicationEdgeCase() {
        Assert.assertEquals(calc.multiply(0, 100), 0);
    }

    //Parameterized Test
    @DataProvider(name = "addData")
    public Object[][] addData() {
        return new Object[][]{
                {2, 3, 5},
                {10, 20, 30},
                {-5, 5, 0}
        };
    }

    @Test(dataProvider = "addData")
    public void testAdditionWithData(int a, int b, int expected) {
        Assert.assertEquals(calc.add(a, b), expected);
    }

    // Test that depends on group 'sanity'
    @Test(dependsOnGroups = {"sanity"}, groups = {"afterSanity"})
    public void testDependingOnSanityGroup() {
        int r = calc.add(10, 20);
        Assert.assertEquals(r, 30);
    }

}
