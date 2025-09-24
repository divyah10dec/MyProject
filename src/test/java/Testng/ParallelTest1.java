package Testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.BrowserFactory;

public class ParallelTest1 {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = BrowserFactory.createChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/menu#");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testSubSubItem1() throws InterruptedException {
        Actions actions = new Actions(driver);
        // Hover and navigate through menu using CSS selectors or XPath
        WebElement mainItem2 = driver.findElement(By.xpath("//a[text()='Main Item 2']"));
        Thread.sleep(1000);
        WebElement subSubList = driver.findElement(By.xpath("//a[text()='SUB SUB LIST']"));
        WebElement subSubItem1 = driver.findElement(By.xpath("//a[text()='Sub Sub Item 1']"));

        actions.moveToElement(mainItem2)
                .pause(500)  // small pause for submenu to appear
                .moveToElement(subSubList)
                .pause(500)
                .moveToElement(subSubItem1)
                .click()
                .build()
                .perform();

        // Print the text
        System.out.println("Thread ID (Test1): " + Thread.currentThread().getId());
        System.out.println("Sub Sub Item 1 Text: " + subSubItem1.getText());
    }
}
