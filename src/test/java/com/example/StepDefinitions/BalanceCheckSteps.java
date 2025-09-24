package com.example.StepDefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class BalanceCheckSteps {
    private int balance;
    private int request;
    private int dispensed;

    @Given("I have a balance of {int} in my account")
    public void i_have_a_balance_of_in_my_account(int amount) {
        this.balance = amount;

    }

    @When("I request {int}")
    public void i_request(int amount) {
        this.request = amount;
        if (request <= balance) {
            dispensed = request;
        } else {
            dispensed = 0;
        }
    }

    @Then("{int} should be dispensed")
    public void ShouldBeDispensed(int amount) {
        Assert.assertEquals(amount, dispensed);
    }
}
