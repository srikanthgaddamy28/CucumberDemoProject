package com.sri.automation.stepdefinitions;

import com.sri.automation.pages.FlipkartHomePage;
import com.sri.automation.pages.FlipkartSearchResultsPage;
import com.sri.automation.pages.FlipkartProductPage;
import com.sri.automation.utils.WebDriverManager;
import io.cucumber.java.en.*;
import org.testng.Assert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FlipkartStepDefinitions {
    private static final Logger logger = LogManager.getLogger(FlipkartStepDefinitions.class);
    
    private FlipkartHomePage homePage;
    private FlipkartSearchResultsPage searchResultsPage;
    private FlipkartProductPage productPage;
    
    public FlipkartStepDefinitions() {
        this.homePage = new FlipkartHomePage(WebDriverManager.getDriver());
        this.searchResultsPage = new FlipkartSearchResultsPage(WebDriverManager.getDriver());
        this.productPage = new FlipkartProductPage(WebDriverManager.getDriver());
    }
    
    @Given("I am on the Flipkart homepage")
    public void i_am_on_the_flipkart_homepage() {
        try {
            homePage.navigateToHomePage();
            Assert.assertTrue(homePage.isHomePage(), "Failed to navigate to Flipkart homepage");

            logger.info("Successfully navigated to Flipkart homepage");
        } catch (Exception e) {
            logger.error("Failed to navigate to Flipkart homepage", e);
            throw e;
        }
    }
    
    @When("I search for {string}")
    public void i_search_for(String productName) {
        try {
            homePage.searchForProduct(productName);

            logger.info("Successfully searched for product: {}", productName);
        } catch (Exception e) {
            logger.error("Failed to search for product: {}", productName, e);
            throw e;
        }
    }
    
    @Then("I should see search results for {string}")
    public void i_should_see_search_results_for(String searchTerm) {
        try {
            Assert.assertTrue(searchResultsPage.areSearchResultsDisplayed(searchTerm), 
                "Search results not displayed for: " + searchTerm);

            logger.info("Search results verified for: {}", searchTerm);
        } catch (Exception e) {
            logger.error("Failed to verify search results for: {}", searchTerm, e);
            throw e;
        }
    }
    
    @And("I should see product listings displayed")
    public void i_should_see_product_listings_displayed() {
        try {
            Assert.assertTrue(searchResultsPage.areProductListingsDisplayed(), 
                "Product listings not displayed");

            logger.info("Product listings verified successfully");
        } catch (Exception e) {
            logger.error("Failed to verify product listings", e);
            throw e;
        }
    }
    
    @When("I click on the first product")
    public void i_click_on_the_first_product() {
        try {
            searchResultsPage.clickFirstProduct();

            logger.info("Successfully clicked on first product");
        } catch (Exception e) {
            logger.error("Failed to click first product", e);
            throw e;
        }
    }
    
    @Then("I should be redirected to the product details page")
    public void i_should_be_redirected_to_the_product_details_page() {
        try {
            Assert.assertTrue(productPage.isProductDetailsPageDisplayed(), 
                "Product details page not displayed");

            logger.info("Product details page verified successfully");
        } catch (Exception e) {
            logger.error("Failed to verify product details page", e);
            throw e;
        }
    }
    
    @And("I should see product information displayed")
    public void i_should_see_product_information_displayed() {
        try {
            Assert.assertTrue(productPage.isProductInformationDisplayed(), 
                "Product information not displayed");

            logger.info("Product information verified successfully");
        } catch (Exception e) {
            logger.error("Failed to verify product information", e);
            throw e;
        }
    }
    
    @When("I open the Mobiles category")
    public void openMobilesCategory() {
        homePage.openMobilesCategory();
    }

    @Then("I should be on the mobiles category page")
    public void verifyMobilesCategoryPage() {
        Assert.assertTrue(homePage.isMobilesCategoryPage(), "Mobiles category page did not open");
    }

    @And("I should see mobile phone listings")
    public void verifyMobilePhoneListings() {
        Assert.assertTrue(homePage.hasMobilePhoneListings(), "No mobile phone listings displayed");
    }
}
