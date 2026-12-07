package com.sri.automation.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PimPage {
    private static final Logger logger = LogManager.getLogger(PimPage.class);
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//label[normalize-space()='Employee Name']/../following-sibling::div//input")
    private WebElement employeeNameField;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    @FindBy(css = ".oxd-table-card")
    private List<WebElement> employeeRows;

    @FindBy(xpath = "//span[contains(.,'Record')]")
    private WebElement recordsFoundLabel;

    public PimPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void searchEmployeeByName(String employeeName) {
        wait.until(ExpectedConditions.visibilityOf(employeeNameField)).click();
        employeeNameField.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        employeeNameField.sendKeys(employeeName);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
        logger.info("Searched for employee: {}", employeeName);
    }

    public boolean areEmployeeRecordsDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(recordsFoundLabel));
            boolean hasRecords = !employeeRows.isEmpty() || recordsFoundLabel.getText().contains("Record");
            logger.info("Employee records displayed: {}", hasRecords);
            return hasRecords;
        } catch (Exception e) {
            logger.error("Failed to verify employee records", e);
            return false;
        }
    }

    public boolean isPimPageDisplayed() {
        try {
            wait.until(ExpectedConditions.urlContains("/pim"));
            return driver.findElements(By.cssSelector("h6.oxd-text--h6")).stream()
                    .anyMatch(el -> el.getText().trim().equalsIgnoreCase("PIM"));
        } catch (Exception e) {
            logger.error("Failed to verify PIM page", e);
            return false;
        }
    }
}
