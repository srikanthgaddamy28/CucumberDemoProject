package com.sri.automation.stepdefinitions;

import com.sri.automation.pages.DashboardPage;
import com.sri.automation.pages.LoginPage;
import com.sri.automation.utils.WebDriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

public class LoginStepDefinitions {
    private static final Logger logger = LogManager.getLogger(LoginStepDefinitions.class);

    private final LoginPage loginPage;
    private final DashboardPage dashboardPage;

    public LoginStepDefinitions() {
        this.loginPage = new LoginPage(WebDriverManager.getDriver());
        this.dashboardPage = new DashboardPage(WebDriverManager.getDriver());
    }

    @Given("I am on the OrangeHRM login page")
    public void i_am_on_the_orangehrm_login_page() {
        loginPage.navigateToLoginPage();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Failed to navigate to OrangeHRM login page");
        logger.info("Successfully navigated to OrangeHRM login page");
    }

    @When("I enter username {string}")
    public void i_enter_username(String username) {
        loginPage.enterUsername(username);
        logger.info("Entered username: {}", username);
    }

    @And("I enter password {string}")
    public void i_enter_password(String password) {
        loginPage.enterPassword(password);
        logger.info("Entered password");
    }

    @And("I click the login button")
    public void i_click_the_login_button() {
        loginPage.clickLogin();
        logger.info("Clicked login button");
    }

    @When("I login with username {string} and password {string}")
    public void i_login_with_username_and_password(String username, String password) {
        loginPage.login(username, password);
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Login failed for user: " + username);
        logger.info("Logged in successfully as: {}", username);
    }

    @Then("I should be redirected to the dashboard")
    public void i_should_be_redirected_to_the_dashboard() {
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard was not displayed after login");
        logger.info("Dashboard redirection verified");
    }

    @And("I should see the dashboard page header")
    public void i_should_see_the_dashboard_page_header() {
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard page header not displayed");
        logger.info("Dashboard page header verified");
    }

    @Then("I should see login error message for invalid credentials")
    public void i_should_see_login_error_message_for_invalid_credentials() {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Login error message not displayed");
        logger.info("Invalid credentials error message verified: {}", loginPage.getErrorMessage());
    }

    @When("I logout from the application")
    public void i_logout_from_the_application() {
        dashboardPage.logout();
        logger.info("Logout action performed");
    }

    @Then("I should be redirected to the login page")
    public void i_should_be_redirected_to_the_login_page() {
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page was not displayed after logout");
        logger.info("Login page redirection verified after logout");
    }
}
