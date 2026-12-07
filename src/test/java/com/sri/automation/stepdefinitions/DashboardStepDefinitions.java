package com.sri.automation.stepdefinitions;

import com.sri.automation.pages.DashboardPage;
import com.sri.automation.utils.WebDriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

public class DashboardStepDefinitions {
    private static final Logger logger = LogManager.getLogger(DashboardStepDefinitions.class);

    private final DashboardPage dashboardPage;

    public DashboardStepDefinitions() {
        this.dashboardPage = new DashboardPage(WebDriverManager.getDriver());
    }

    @And("I navigate to the {string} module")
    public void i_navigate_to_the_module(String moduleName) {
        dashboardPage.openMenu(moduleName);
        logger.info("Navigated to module: {}", moduleName);
    }

    @Then("I should be on the {string} module page")
    public void i_should_be_on_the_module_page(String moduleName) {
        Assert.assertTrue(dashboardPage.isModulePageDisplayed(moduleName),
                moduleName + " module page was not displayed");
        logger.info("{} module page verified", moduleName);
    }
}
