package Testng;

import listeners.CustomListener;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.BrowserFactory;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

// Attach the listener
@Listeners(CustomListener.class)
public class BrokenLinksTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = BrowserFactory.createChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/broken");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void validateAllLinks() {
        List<WebElement> links = driver.findElements(By.tagName("a"));

        for (WebElement link : links) {
            String url = link.getAttribute("href");

            if (url != null && !url.isEmpty()) {
                try {
                    HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
                    connection.setRequestMethod("HEAD");
                    connection.connect();
                    int responseCode = connection.getResponseCode();

                    Assert.assertTrue(responseCode < 400,
                            "Broken link found: " + url + " | Response code: " + responseCode);

                } catch (Exception e) {
                    Assert.fail("Exception for URL: " + url + " | " + e.getMessage());
                }
            }
        }
    }
}