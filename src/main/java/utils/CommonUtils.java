package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;


public class CommonUtils {
    private WebDriver driver;
    private static JavascriptExecutor js;

    // Constructor to initialize driver
    public CommonUtils(WebDriver driver) {
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
    }

    // Scroll down by pixels
    public static void scrollByPixels(int x, int y) {
        js.executeScript("window.scrollBy(x,y)");
    }

    // Scroll to bottom of page
    public void scrollToBottom() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    // Scroll to top of page
    public void scrollToTop() {
        js.executeScript("window.scrollTo(0, 0);");
    }

    // Scroll to a specific element
    public void scrollToElement(WebElement element, boolean alignToTop) {
        js.executeScript("arguments[0].scrollIntoView(arguments[1]);", element, alignToTop);
    }

    public static void clickByActions(WebDriver driver, WebElement element) {
        Actions actions = new Actions(driver);
        actions.click(element);

    }

    public static void clickElement(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    public static void explicitWait(WebDriver driver, WebElement element){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static void fluentWait(WebDriver driver){
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class);
    }

    public static void selectDropdownByVisibleText(WebElement element, String value){
        Select select = new Select(element);
        select.selectByVisibleText(value);
    }

    public static void selectDropdownByValue(WebElement element, String value){
        Select select = new Select(element);
        select.selectByValue(value);
    }
}
