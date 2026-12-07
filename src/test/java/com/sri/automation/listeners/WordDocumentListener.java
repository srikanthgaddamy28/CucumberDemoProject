package com.sri.automation.listeners;

import com.sri.automation.utils.ScreenshotUtils;
import com.sri.automation.utils.WebDriverManager;
import com.sri.automation.utils.WordDocumentGenerator;
import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class WordDocumentListener implements ConcurrentEventListener {
    private final Map<UUID, WordDocumentGenerator> documents = new ConcurrentHashMap<>();

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestCaseStarted.class, event -> {
            TestCase test = event.getTestCase();
            documents.put(test.getId(), new WordDocumentGenerator(test.getName()));
        });
        publisher.registerHandlerFor(TestStepFinished.class, this::recordStep);
        publisher.registerHandlerFor(TestCaseFinished.class, event ->
                documents.remove(event.getTestCase().getId()).saveDocument(status(event.getResult())));
    }

    private void recordStep(TestStepFinished event) {
        Result result = event.getResult();
        TestStep testStep = event.getTestStep();
        String description;
        if (testStep instanceof PickleStepTestStep) {
            Step step = ((PickleStepTestStep) testStep).getStep();
            description = step.getKeyword() + step.getText();
        } else if (result.getError() != null) {
            description = ((HookTestStep) testStep).getHookType() + " hook";
        } else {
            return;
        }

        String details = result.getError() == null ? "" : result.getError().toString();
        String screenshot = null;
        WebDriver driver = WebDriverManager.getDriver();
        if (result.getStatus() != Status.SKIPPED && driver != null) {
            try {
                screenshot = ScreenshotUtils.captureScreenshot(driver, testStep.getId().toString());
            } catch (WebDriverException e) {
                details += " Screenshot capture failed: " + e.getMessage();
            }
        }
        documents.get(event.getTestCase().getId()).addTestStep(description, status(result), screenshot, details);
    }

    private static String status(Result result) {
        switch (result.getStatus()) {
            case PASSED: return "PASS";
            case SKIPPED: return "SKIPPED";
            default: return "FAIL";
        }
    }
}
