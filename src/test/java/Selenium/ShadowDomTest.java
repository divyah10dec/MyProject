package Selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class ShadowDomTest {
    WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://books-pwakit.appspot.com/");
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void searchBookInShadowDom() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Step 1: Get shadow root element (app-header -> app-toolbar -> book-app)
        WebElement shadowHost = driver.findElement(By.tagName("book-app"));
        SearchContext shadowRoot = (SearchContext) js.executeScript("return arguments[0].shadowRoot", shadowHost);

        // Step 2: Inside shadowRoot, locate the input field
        WebElement inputField = shadowRoot.findElement(By.cssSelector("app-header app-toolbar input#input"));

        // Step 3: Enter book name
        inputField.sendKeys("Science");

        // Step 4: Simulate ENTER key to search
        inputField.sendKeys(Keys.ENTER);

        Thread.sleep(3000); // just to visually verify
    }
}