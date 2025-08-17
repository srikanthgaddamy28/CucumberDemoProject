package com.sri.automation.stepdefinitions;

import com.sri.automation.utils.WebDriverManager;
import com.sri.automation.utils.ScreenshotUtils;
import org.testng.ITestResult;
import org.testng.Reporter;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Hooks {
    private static final Logger logger = LogManager.getLogger(Hooks.class);
    
    @Before
    public void setUp(Scenario scenario) {
        try {
            String browserName = System.getProperty("browser", "chrome");
            WebDriverManager.initializeDriver(browserName);
            logger.info("Test setup completed for scenario: {}", scenario.getName());
        } catch (Exception e) {
            logger.error("Failed to setup test for scenario: {}", scenario.getName(), e);
            throw new RuntimeException("Test setup failed", e);
        }
    }
    
    @AfterStep
    public void attachStepScreenshot(Scenario scenario) {
        WebDriver driver = WebDriverManager.getDriver();
        if (driver instanceof TakesScreenshot) {
            try {
                byte[] image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(image, "image/png", "Step screenshot");
            } catch (WebDriverException e) {
                logger.warn("Could not attach screenshot for {}", scenario.getName(), e);
            }
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                logger.error("Scenario failed: {}", scenario.getName());
            } else {
                logger.info("Scenario passed: {}", scenario.getName());
            }
            
            ITestResult result = Reporter.getCurrentTestResult();
            if (result != null && WebDriverManager.getDriver() != null) {
                String name = scenario.getName().replaceAll("[^a-zA-Z0-9]+", "_");
                String path = ScreenshotUtils.captureScreenshot(WebDriverManager.getDriver(), name);
                if (path != null) {
                    result.setAttribute(ScreenshotUtils.RESULT_SCREENSHOT, path);
                }
            }
        } catch (Exception e) {
            logger.error("Failed to capture final screenshot for scenario: {}", scenario.getName(), e);
        } finally {
            WebDriverManager.quitDriver();
        }
    }
}
