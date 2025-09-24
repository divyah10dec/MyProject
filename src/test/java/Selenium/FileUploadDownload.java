package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import utils.BrowserFactory;

import java.io.File;

public class FileUploadDownload {
    WebDriver driver;
    String baseUrl = "https://demoqa.com/upload-download";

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
    public void fileUploadTest() {
        // Locate file input and upload a file
        WebElement uploadInput = driver.findElement(By.id("uploadFile"));
        String filePath = System.getProperty("user.dir") + "\\src\\test\\resources\\sample.txt"; // sample file
        uploadInput.sendKeys(filePath);

        // Validate upload success message
        WebElement uploadedFilePath = driver.findElement(By.id("uploadedFilePath"));
        Assert.assertTrue(uploadedFilePath.getText().contains("sample.txt"), "File not uploaded successfully!");
    }

    @Test
    public void fileDownloadTest() throws InterruptedException {

        // Click on Download button
        driver.findElement(By.id("downloadButton")).click();

        // Wait for download (simple sleep or better: custom wait until file exists)
        Thread.sleep(5000);

        // Verify file is downloaded
        String downloadPath = System.getProperty("user.dir") + "/downloads";
        File downloadedFile = new File(downloadPath + "/sampleFile.jpeg"); // filename from site

        Assert.assertTrue(downloadedFile.exists(), "File not downloaded!");
    }
}
