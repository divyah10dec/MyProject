package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {

    public static String takeScreenshot(WebDriver driver, String testName) {
        if (driver == null) return null;

        String destDir = System.getProperty("user.dir") + "/test-output/screenshots/";
        new File(destDir).mkdirs();
        String filePath = destDir + testName + "_" + System.currentTimeMillis() + ".png";

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(filePath));
            return filePath;
        } catch (WebDriverException | IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}