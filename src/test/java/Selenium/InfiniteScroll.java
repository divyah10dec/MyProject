package Selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.*;
import java.util.List;

public class InfiniteScroll {
    WebDriver driver;
    String baseUrl = "https://the-internet.herokuapp.com/infinite_scroll";

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(baseUrl);
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testInfiniteScroll() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Actions actions = new Actions(driver);

        // Scroll multiple times until we get enough paragraphs
        for (int i = 0; i < 15; i++) {
            // Scroll using Actions (Page Down)
            actions.sendKeys(Keys.PAGE_DOWN).perform();
            Thread.sleep(1000);

            // Scroll using JS (pixel scroll)
            js.executeScript("window.scrollBy(0, 500)");
            Thread.sleep(1000);
        }

        // Fetch all paragraph elements loaded
        List<WebElement> paragraphs = driver.findElements(By.className("jscroll-added"));

        System.out.println("Total paragraphs loaded: " + paragraphs.size());

        // Validate at least 10 paragraphs are loaded
        if (paragraphs.size() >= 10) {
            System.out.println("Infinite scroll loaded enough content.");
        } else {
            System.out.println("Not enough content loaded.");
        }

        // Print last 10 paragraphs
        System.out.println("\n--- Last 10 Paragraphs ---");
        int start = Math.max(0, paragraphs.size() - 10);
        for (int i = start; i < paragraphs.size(); i++) {
            System.out.println((i + 1) + ". " + paragraphs.get(i).getText());
        }
    }
}