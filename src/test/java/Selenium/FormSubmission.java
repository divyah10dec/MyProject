package Selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import utils.BrowserFactory;
import utils.CommonUtils;

public class FormSubmission {

    WebDriver driver;
    String baseUrl = "https://demoqa.com/automation-practice-form";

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
    public void testFormSubmission() throws InterruptedException {
        // Fill in text fields
        driver.findElement(By.id("firstName")).sendKeys("John");
        driver.findElement(By.id("lastName")).sendKeys("Doe");
        driver.findElement(By.id("userEmail")).sendKeys("john.doe@example.com");


        Thread.sleep(1000);
        // Select Gender (radio button)
        driver.findElement(By.xpath("//label[text()='Male']")).click();

        // Mobile number
        driver.findElement(By.id("userNumber")).sendKeys("9876543210");

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0,500)");

        // Date of Birth
        WebElement dob = driver.findElement(By.id("dateOfBirthInput"));
        dob.click();
        driver.findElement(By.className("react-datepicker__year-select")).sendKeys("1995");
        driver.findElement(By.className("react-datepicker__month-select")).sendKeys("May");
        driver.findElement(By.xpath("//div[text()='15']")).click();

        // Subjects
        WebElement subject = driver.findElement(By.id("subjectsInput"));
        subject.sendKeys("Maths");
        subject.sendKeys(Keys.ENTER);

        Thread.sleep(1000);
        // Hobbies
        driver.findElement(By.xpath("//label[text()='Sports']")).click();

//        // Upload File
//        WebElement upload = driver.findElement(By.id("uploadPicture"));
//        upload.sendKeys(System.getProperty("user.dir") + "/src/test/resources/sample.png");

        // Address
        driver.findElement(By.id("currentAddress")).sendKeys("123 Test Street, Test City");

        // State and City
        driver.findElement(By.id("react-select-3-input")).sendKeys("NCR");
        driver.findElement(By.id("react-select-3-input")).sendKeys(Keys.ENTER);

        driver.findElement(By.id("react-select-4-input")).sendKeys("Delhi");
        driver.findElement(By.id("react-select-4-input")).sendKeys(Keys.ENTER);

        // Submit
        driver.findElement(By.id("submit")).click();

        Thread.sleep(2000);

        // Verify Success Message
        WebElement successTitle = driver.findElement(By.id("example-modal-sizes-title-lg"));
        Assert.assertEquals(successTitle.getText(), "Thanks for submitting the form");

        // Verify submitted values (example)
        String submittedName = driver.findElement(By.xpath("//td[text()='Student Name']/following-sibling::td")).getText();
        Assert.assertEquals(submittedName, "John Doe");

        String submittedEmail = driver.findElement(By.xpath("//td[text()='Student Email']/following-sibling::td")).getText();
        Assert.assertEquals(submittedEmail, "john.doe@example.com");
    }

}
