package com.example.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AmazonResultsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final List<By> firstProductLinkLocators = List.of(
            By.cssSelector("div.s-main-slot div[data-component-type='s-search-result'] a.a-link-normal.s-line-clamp-2"),
            By.cssSelector("div.s-main-slot div[data-component-type='s-search-result'] h2 a"),
            By.cssSelector("div[data-component-type='s-search-result'] h2 a"),
            By.cssSelector("h2.a-size-mini a.a-link-normal"));

    public AmazonResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void applyFourStarsAndAboveFilter() {
        String currentUrl = driver.getCurrentUrl();
        String filteredUrl = appendFourStarFilter(currentUrl);
        driver.get(filteredUrl);
        findFirstProductLink();
    }

    public void clickFirstProduct() {
        WebElement firstProduct = findFirstProductLink();
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", firstProduct);
        firstProduct.sendKeys(Keys.chord(Keys.COMMAND, Keys.ENTER));
    }

    private WebElement findFirstProductLink() {
        for (By locator : firstProductLinkLocators) {
            try {
                return wait.until(ExpectedConditions.elementToBeClickable(locator));
            } catch (Exception ignored) {
                // Try next locator variant.
            }
        }
        throw new NoSuchElementException("Could not find the first product link in search results.");
    }

    private String appendFourStarFilter(String url) {
        String filter = "p_72%3A1248879011";
        if (url.contains("rh=")) {
            return url + "%2C" + filter;
        }
        return url + (url.contains("?") ? "&" : "?") + "rh=" + filter;
    }
}
