package Testng;

import org.apache.commons.io.output.BrokenWriter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.BrowserFactory;

public class GooglePageValidation {

    WebDriver driver;
    String baseUrl =  "https://www.google.com";

    @BeforeMethod
    public void setUp(){
        driver = BrowserFactory.createChromeDriver();
        driver.manage().window().maximize();
        driver.get(baseUrl);
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }

    @Test(priority = 1)
    public void verifyTitle(){
        String pageTitle = driver.getTitle();
        Assert.assertEquals(pageTitle, "Google", "Title doesn't match");
    }

    @Test(priority = 2)
    public void verifyPageLoad(){
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("google.com"),"Page not loaded properly");
    }
}
