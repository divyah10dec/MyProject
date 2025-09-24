package Selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.BrowserFactory;

import java.time.Duration;

public class AlertHandling {
    WebDriver driver;
    WebDriverWait wait;
    String baseUrl = "https://demoqa.com/alerts#google_vignette";

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(baseUrl);
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void handleAlert1() {
        driver.findElement(By.id("alertButton")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String alertMsg = alert.getText();
        Assert.assertEquals(alertMsg, "You clicked a button");
        alert.accept();
    }

    @Test
    public void handleAlert2() {
        driver.findElement(By.id("timerAlertButton")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent()); // waits 5 sec
        String alertMsg = alert.getText();
        Assert.assertEquals(alertMsg, "This alert appeared after 5 seconds");
        alert.accept();
    }

    @Test
    public void handleAlert3() {
        driver.findElement(By.id("confirmButton")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String alertMsg = alert.getText();
        Assert.assertEquals(alertMsg, "Do you confirm action?");
        alert.dismiss(); // cancel button
        String resultText = driver.findElement(By.id("confirmResult")).getText();
        Assert.assertTrue(resultText.contains("You selected Cancel"));
    }

    @Test
    public void handleAlert4() {
        driver.findElement(By.id("promtButton")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String alertMsg = alert.getText();
        Assert.assertEquals(alertMsg, "Please enter your name");

        String name = "John Doe";
        alert.sendKeys(name); // enter text
        alert.accept(); // OK button

        String resultText = driver.findElement(By.id("promptResult")).getText();
        Assert.assertTrue(resultText.contains(name), "Prompt result did not contain entered text");
    }
}