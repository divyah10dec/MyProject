package Testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.BrowserFactory;

public class TestDependencyTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = BrowserFactory.createChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/webtables");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Test 1: Verify page title
    @Test
    public void testPageTitle() {
        String actualTitle = driver.getTitle();
        String expectedTitle = "DEMOQA";
        Assert.assertEquals(actualTitle, expectedTitle, "Page title does not match.");
    }

    // Test 2: Add a new item to the web table (depends on Test 1)
    @Test(dependsOnMethods = {"testPageTitle"})
    public void testAddItem() {
        driver.findElement(By.id("addNewRecordButton")).click();

        // Fill the form
        driver.findElement(By.id("firstName")).sendKeys("John");
        driver.findElement(By.id("lastName")).sendKeys("Doe");
        driver.findElement(By.id("userEmail")).sendKeys("john.doe@example.com");
        driver.findElement(By.id("age")).sendKeys("30");
        driver.findElement(By.id("salary")).sendKeys("5000");
        driver.findElement(By.id("department")).sendKeys("QA");

        // Submit
        driver.findElement(By.id("submit")).click();
    }

    // Test 3: Verify the table contains the newly added item (depends on Test 2)
    @Test(dependsOnMethods = {"testAddItem"})
    public void testVerifyTableData() {
        boolean isPresent = false;

        // Locate all rows
        for (WebElement row : driver.findElements(By.cssSelector(".rt-tr-group"))) {
            if (row.getText().contains("John") && row.getText().contains("Doe")) {
                isPresent = true;
                break;
            }
        }

        Assert.assertTrue(isPresent, "Newly added item not found in the table!");
    }
}