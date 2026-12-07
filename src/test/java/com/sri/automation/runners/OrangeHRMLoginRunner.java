package com.sri.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "classpath:features/OrangeHRM.feature",
    glue = "com.sri.automation.stepdefinitions",
    tags = "@login",
    plugin = {
        "pretty",
        "com.sri.automation.listeners.WordDocumentListener",
        "json:test-output/qmetry-reports/OrangeHRMLogin.json",
        "html:target/orangehrm-login/report.html"
    },
    monochrome = true
)
public class OrangeHRMLoginRunner extends AbstractTestNGCucumberTests {
}
