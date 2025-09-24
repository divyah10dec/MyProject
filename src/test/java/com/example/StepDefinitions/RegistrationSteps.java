package com.example.StepDefinitions;

import com.example.PageObjects.RegistrationPage;
import io.cucumber.java.en.*;
import utils.TestContext;

public class RegistrationSteps {
    private TestContext context;
    private RegistrationPage registrationPage;

    public RegistrationSteps(TestContext context) {
        this.context = context;
        registrationPage = new RegistrationPage(context.getDriver());
    }

    @Given("I navigate to the registration page")
    public void navigateToRegistrationPage() {
        context.getDriver().get("http://automationpractice.com/index.php?controller=authentication&back=my-account");
    }

    @When("I enter valid registration details")
    public void enterValidDetails() {
        registrationPage.enterEmail("user" + System.currentTimeMillis() + "@test.com");
        registrationPage.fillDetails("John", "Doe", "Password123");
    }

    @And("I submit the registration form")
    public void submitForm() {
        registrationPage.submitForm();
    }

    @Then("I should see a confirmation message")
    public void verifyConfirmation() {
        // Assertion placeholder
    }
}