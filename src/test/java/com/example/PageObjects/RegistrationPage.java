package com.example.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {
    private WebDriver driver;

    private By emailField = By.id("email_create");
    private By submitCreate = By.id("SubmitCreate");
    private By firstName = By.id("customer_firstname");
    private By lastName = By.id("customer_lastname");
    private By password = By.id("passwd");
    private By registerBtn = By.id("submitAccount");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(submitCreate).click();
    }

    public void fillDetails(String fName, String lName, String pwd) {
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(password).sendKeys(pwd);
    }

    public void submitForm() {
        driver.findElement(registerBtn).click();
    }
}