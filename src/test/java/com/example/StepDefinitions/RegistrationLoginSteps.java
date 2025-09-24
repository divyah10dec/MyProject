package com.example.StepDefinitions;

import com.example.PageObjects.RegistrationLoginPage;
import com.example.PageObjects.RegistrationPage;
import io.cucumber.java.en.*;
import utils.TestContext;

public class RegistrationLoginSteps {
    private TestContext context;
    private RegistrationLoginPage loginPage;

    public RegistrationLoginSteps(TestContext context) {
        this.context = context;
        loginPage = new RegistrationLoginPage(context.getDriver());
    }

    @Given("I am on the login page")
    public void navigateToLoginPage() {
        context.getDriver().get("http://automationpractice.com/index.php?controller=authentication&back=my-account");
    }

    @When("I enter valid login credentials")
    public void enterValidCredentials() {
        loginPage.login("testuser@test.com", "Password123");
    }

    @Then("I should be redirected to my account dashboard")
    public void verifyDashboard() {
        // Assertion placeholder
    }

    @Given("I am signed in")
    public void iAmSignedIn() {
        navigateToLoginPage();
        loginPage.login("testuser@test.com", "Password123");
    }

    @When("I click the sign-out button")
    public void clickSignOut() {
        loginPage.signOut();
    }

    @Then("I should be redirected to the login page")
    public void verifySignOut() {
        // Assertion placeholder
    }
}