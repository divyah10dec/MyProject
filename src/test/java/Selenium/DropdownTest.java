package Selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.BrowserFactory;

public class DropdownTest {

    WebDriver driver;
    String baseUrl = "https://demoqa.com/select-menu";

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(baseUrl);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void testDropdownSelections() throws InterruptedException {
        // Modern Select dropdown (Select Value)
        WebElement selectValue = driver.findElement(By.id("react-select-2-input"));
        selectValue.sendKeys("Group 1, option 1");
        selectValue.sendKeys(Keys.ENTER);

        WebElement selectedValue = driver.findElement(By.xpath("//div[@id='withOptGroup']//div[contains(@class,'singleValue')]"));
        Assert.assertEquals(selectedValue.getText(), "Group 1, option 1");

        // Modern Select One
        WebElement selectOne = driver.findElement(By.id("react-select-3-input"));
        selectOne.sendKeys("Dr.");
        selectOne.sendKeys(Keys.ENTER);
        WebElement selectedOne = driver.findElement(By.xpath("//div[@id='selectOne']//div[contains(@class,'singleValue')]"));
        Assert.assertEquals(selectedOne.getText(), "Dr.");

        // Old Style Select Menu
        Select oldStyleSelect = new Select(driver.findElement(By.id("oldSelectMenu")));
        oldStyleSelect.selectByVisibleText("Green");
        Assert.assertEquals(oldStyleSelect.getFirstSelectedOption().getText(), "Green");

        // Multiselect dropdown
        WebElement multiSelect = driver.findElement(By.id("react-select-4-input"));
        multiSelect.sendKeys("Red");
        multiSelect.sendKeys(Keys.ENTER);
        multiSelect.sendKeys("Blue");
        multiSelect.sendKeys(Keys.ENTER);

        // Verify at least 2 values selected
        Assert.assertTrue(driver.findElements(By.cssSelector("#selectMenuContainer div.css-12jo7m5")).size() >= 2);

        // Standard multi select dropdown
        Select standardMultiSelect = new Select(driver.findElement(By.id("cars")));
        standardMultiSelect.selectByVisibleText("Volvo");
        standardMultiSelect.selectByVisibleText("Saab");

        Assert.assertTrue(standardMultiSelect.getAllSelectedOptions().size() >= 2);
    }
}