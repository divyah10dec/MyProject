package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.BrowserFactory;

import java.util.HashMap;
import java.util.Map;

public class LoginFeature {

    WebDriver driver;
    String baseUrl = "https://the-internet.herokuapp.com/login";

    @BeforeTest
    public void setup() {
        driver = BrowserFactory.createChromeDriver();
        driver.manage().window().maximize();
        driver.get(baseUrl);
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }

    @Test(priority = 1)
    public void validateLogin() throws InterruptedException {
        //Enter valid credentials
        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("tomsmith");
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("SuperSecretPassword!");

        //Click on Login Button
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(1000);
        WebElement successMessage = driver.findElement(By.id("flash"));
        Assert.assertTrue(successMessage.getText().contains("You logged into a secure area!"),
                "Success message not found");
        Thread.sleep(1000);
        //Logout
        driver.findElement(By.linkText("Logout")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test(priority = 2)
    public void invalidLoginTest() throws InterruptedException {
        //Enter invalid credentials
        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("invalidUser");
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("invalidPassword");

        //Click on Login Button
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(1000);

        WebElement errorMessage = driver.findElement(By.id("flash"));
        Assert.assertTrue(errorMessage.getText().contains("Your username is invalid!"),
                "Error message not found");
    }
}
