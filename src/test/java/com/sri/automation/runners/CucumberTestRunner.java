package com.sri.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.sri.automation.stepdefinitions"},
    tags = "@smoke",
    plugin = {
        "pretty",
        "com.sri.automation.listeners.WordDocumentListener",
        "html:test-output/cucumber-reports/smoke.html",
        "json:test-output/qmetry-reports/Cucumber.json",
        "junit:test-output/cucumber-reports/Cucumber.xml"
    },
    monochrome = true,
    publish = false
)
public class CucumberTestRunner extends AbstractTestNGCucumberTests {
    
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
