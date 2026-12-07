package com.sri.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "classpath:features/FlipkartSearch.feature",
    glue = "com.sri.automation.stepdefinitions",
    tags = "@search",
    plugin = {"pretty",
        "com.sri.automation.listeners.WordDocumentListener", "json:test-output/qmetry-reports/FlipkartSearch.json",
        "html:target/flipkart-search/report.html"},
    monochrome = true
)
public class FlipkartSearchRunner extends AbstractTestNGCucumberTests {
}
