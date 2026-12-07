package com.sri.automation.stepdefinitions;

import com.sri.automation.pages.PimPage;
import com.sri.automation.utils.WebDriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

public class PimStepDefinitions {
    private static final Logger logger = LogManager.getLogger(PimStepDefinitions.class);

    private final PimPage pimPage;

    public PimStepDefinitions() {
        this.pimPage = new PimPage(WebDriverManager.getDriver());
    }

    @And("I search for employee {string}")
    public void i_search_for_employee(String employeeName) {
        pimPage.searchEmployeeByName(employeeName);
        logger.info("Searched for employee: {}", employeeName);
    }

    @Then("I should see employee records displayed")
    public void i_should_see_employee_records_displayed() {
        Assert.assertTrue(pimPage.areEmployeeRecordsDisplayed(), "Employee records were not displayed");
        logger.info("Employee records verified successfully");
    }
}
