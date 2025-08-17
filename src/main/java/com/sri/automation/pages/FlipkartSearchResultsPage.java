package com.sri.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Quotes;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class FlipkartSearchResultsPage {
    private static final By PRODUCTS = By.cssSelector("[data-id] a[href*='/p/']");
    private static final By RESULTS_HEADING = By.xpath("//span[contains(text(), 'results for')]");
    private static final By MIN_PRICE = By.xpath("//select[option[@value='Min']]");
    private static final By MAX_PRICE = By.xpath("//select[option[@value='Max']]");
    private static final By BRAND_SECTION = By.xpath("//section[.//div[text()='Brand']]");
    private static final By SELLING_PRICE = By.cssSelector(".hZ3P6w");
    private final WebDriver driver;
    private final WebDriverWait wait;
    private int minimumPrice;
    private int maximumPrice;

    public FlipkartSearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.wait.ignoring(StaleElementReferenceException.class);
    }

    public boolean areSearchResultsDisplayed(String searchTerm) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(RESULTS_HEADING, searchTerm));
    }

    public boolean areProductListingsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(PRODUCTS)).isDisplayed();
    }

    public void clickFirstProduct() {
        Set<String> existingWindows = driver.getWindowHandles();
        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(PRODUCTS));
        product.click();
        wait.until(d -> {
            for (String handle : d.getWindowHandles()) {
                if (!existingWindows.contains(handle)) {
                    d.switchTo().window(handle);
                    break;
                }
            }
            return d.getCurrentUrl().contains("/p/");
        });
    }

    public void applyPriceFilter(String priceRange) {
        String[] bounds = priceRange.split(" - ");
        minimumPrice = parsePrice(bounds[0]);
        maximumPrice = parsePrice(bounds[1]);
        selectPrice(MIN_PRICE, minimumPrice);
        selectPrice(MAX_PRICE, maximumPrice);
    }

    private void selectPrice(By control, int amount) {
        String previousUrl = driver.getCurrentUrl();
        Select select = new Select(wait.until(ExpectedConditions.elementToBeClickable(control)));
        select.selectByValue(Integer.toString(amount));
        wait.until(d -> !d.getCurrentUrl().equals(previousUrl));
        wait.until(d -> new Select(d.findElement(control)).getFirstSelectedOption()
                .getAttribute("value").equals(Integer.toString(amount)));
    }

    public void applyBrandFilter(String brandName) {
        WebElement section = wait.until(ExpectedConditions.visibilityOfElementLocated(BRAND_SECTION));
        By brand = By.xpath(".//label[.//div[text()=" + Quotes.escape(brandName) + "]]");
        if (section.findElements(brand).stream().noneMatch(WebElement::isDisplayed)) {
            section.findElement(By.xpath(".//div[text()='Brand']")).click();
        }
        wait.until(d -> d.findElement(BRAND_SECTION).findElement(brand)).click();
    }

    public boolean areFilteredResultsDisplayed(String expectedBrand) {
        return wait.until(d -> {
            List<WebElement> cards = d.findElements(PRODUCTS);
            return !cards.isEmpty() && cards.stream().allMatch(card -> {
                String title = card.findElement(By.cssSelector("img[alt]")).getAttribute("alt");
                return title.regionMatches(true, 0, expectedBrand + " ", 0, expectedBrand.length() + 1);
            });
        });
    }

    public boolean areProductsInPriceRange() {
        List<WebElement> cards = driver.findElements(PRODUCTS);
        if (cards.isEmpty()) {
            return false;
        }
        for (WebElement card : cards) {
            int price = parsePrice(card.findElement(SELLING_PRICE).getText());
            if (price < minimumPrice || price > maximumPrice) {
                return false;
            }
        }
        return true;
    }

    private static int parsePrice(String text) {
        return Integer.parseInt(text.replace("₹", "").replace(",", "").trim());
    }
}
