package Selenium;

import io.cucumber.java.eo.Se;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import utils.BrowserFactory;
import utils.CommonUtils;

public class SeleniumTest {
    WebDriver driver;

    @BeforeTest
    public void setup() {
        //setup
        driver = BrowserFactory.createChromeDriver();
        //navigation
        //driver.get("https://practice.expandtesting.com");

    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }

    @Test(priority = 1)
    public void validateInputPage() throws InterruptedException {
        driver.navigate().to("https://practice.expandtesting.com/inputs");

        //maximize and page details
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        CommonUtils.explicitWait(driver, driver.findElement(By.id("input-number")));
        //submit a form sending inputs
        driver.findElement(By.id("input-number")).sendKeys("12345");
        driver.findElement(By.id("input-text")).sendKeys("Text");
        driver.findElement(By.id("input-password")).sendKeys("password");
        Thread.sleep(3000);

        //select date and time
        WebElement datePicker = driver.findElement(By.id("input-date"));
        datePicker.sendKeys("10-09-2022");

        driver.findElement(By.id("btn-display-inputs")).click();
        Thread.sleep(3000);
    }

    @Test(priority = 0)
    public void handleDropdown() throws InterruptedException {
        driver.get("https://practice.expandtesting.com/dropdown");
        driver.manage().window().maximize();
        Thread.sleep(1000);
        WebElement selectDropdown1 = driver.findElement(By.id("dropdown"));
        CommonUtils.selectDropdownByVisibleText(selectDropdown1, "Option 2");
        Thread.sleep(3000);

        WebElement selectDropdown2 = driver.findElement(By.name("country"));
        CommonUtils.selectDropdownByVisibleText(selectDropdown2, "Guadeloupe");
        Thread.sleep(3000);

    }


}
