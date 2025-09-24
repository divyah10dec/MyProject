package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import utils.BrowserFactory;
import utils.CommonUtils;

import java.util.List;

public class IdentifyDynamicElement {
    WebDriver driver;
    String baseUrl = "https://www.seleniumeasy.com/lander";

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

    @Test
    public void dynamicElementValidation() throws InterruptedException {
        Thread.sleep(5000);
        WebElement SeleniumTestingLink = driver.findElement(By.xpath("//div/span[contains(.,'Selenium')]"));
        CommonUtils.clickElement(driver, SeleniumTestingLink);

        Thread.sleep(2000); // wait for results to load

        List<WebElement> links = driver.findElements(By.xpath("//a[@href]"));

        int index = 1;
        for (WebElement link : links) {
            System.out.println("Title" + link.getText());
            System.out.println("Url" + link.getAttribute("href"));
            index++;
        }

        if (links.size() > 2) {
            links.get(1).click();
            System.out.println("Second search result " + driver.getTitle());
        }

    }
}
