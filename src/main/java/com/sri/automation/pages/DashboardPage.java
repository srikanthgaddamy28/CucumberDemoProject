package com.sri.automation.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {
    private static final Logger logger = LogManager.getLogger(DashboardPage.class);
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = "h6.oxd-text--h6")
    private WebElement pageHeader;

    @FindBy(css = ".oxd-userdropdown-tab")
    private WebElement userDropdown;

    @FindBy(xpath = "//a[normalize-space()='Logout']")
    private WebElement logoutLink;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public boolean isDashboardDisplayed() {
        try {
            wait.until(ExpectedConditions.urlContains("/dashboard"));
            wait.until(ExpectedConditions.visibilityOf(pageHeader));
            boolean displayed = pageHeader.getText().trim().equalsIgnoreCase("Dashboard");
            logger.info("Dashboard displayed: {}", displayed);
            return displayed;
        } catch (Exception e) {
            logger.error("Failed to verify dashboard", e);
            return false;
        }
    }

    public void openMenu(String menuName) {
        By menuLocator = By.xpath("//span[normalize-space()='" + menuName + "']");
        wait.until(ExpectedConditions.elementToBeClickable(menuLocator)).click();
        logger.info("Opened menu: {}", menuName);
    }

    public boolean isModulePageDisplayed(String moduleName) {
        try {
            wait.until(ExpectedConditions.visibilityOf(pageHeader));
            boolean displayed = pageHeader.getText().trim().equalsIgnoreCase(moduleName);
            logger.info("{} module displayed: {}", moduleName, displayed);
            return displayed;
        } catch (Exception e) {
            logger.error("Failed to verify {} module page", moduleName, e);
            return false;
        }
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(userDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
        logger.info("Logged out successfully");
    }
}
