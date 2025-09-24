package com.example.TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/Features/WithDrawCash.feature",
        glue = {"com.example.StepDefinitions", "com.example.Selenium_Hooks"},
        plugin = {"pretty", "html:target/cucumber-reports.html"},
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // keep empty - cucumber-testng takes care of execution
}