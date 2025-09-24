package Testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.BrowserFactory;

public class LoginTestWithDataProvider {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = BrowserFactory.createChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // DataProvider with parallel = true
    @DataProvider(name = "loginData", parallel = true)
    public Object[][] loginData() {
        return new Object[][] {
                {"tomsmith", "SuperSecretPassword!", true},   // valid credentials
                {"invalidUser", "invalidPass", false}         // invalid credentials
        };
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password, boolean isValid) {
        // Step 1: Enter username and password
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));

        usernameField.sendKeys(username);
        passwordField.sendKeys(password);
        loginButton.click();

        // Step 2: Validate the outcome
        WebElement messageElement = driver.findElement(By.id("flash"));
        String messageText = messageElement.getText();

        if (isValid) {
            Assert.assertTrue(messageText.contains("You logged into a secure area!"),
                    "Expected success message not found for valid credentials.");
        } else {
            Assert.assertTrue(messageText.contains("Your username is invalid!") ||
                            messageText.contains("Your password is invalid!"),
                    "Expected error message not found for invalid credentials.");
        }

        // Step 3: Log the thread ID to check parallel execution
        System.out.println("Thread ID: " + Thread.currentThread().getId() + " | User: " + username);
    }
}