package com.example.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.time.Duration;

public class AmazonResultsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Amazon can render this filter with different labels and nested tags by region.
    private final List<By> fourStarsFilterLocators = List.of(
            By.xpath("//li[contains(@id,'p_72') and .//span[contains(normalize-space(),'4') and contains(normalize-space(),'Stars')]]//a"),
            By.xpath("//a[contains(@aria-label,'4 Stars') or contains(@aria-label,'4 stars')]"),
            By.xpath("//span[contains(normalize-space(),'4 Stars & Up')]/ancestor::a[1]"));
    private final List<By> firstProductLinkLocators = List.of(
            By.cssSelector("div.s-main-slot div[data-component-type='s-search-result'] h2 a"),
            By.cssSelector("div[data-component-type='s-search-result'] h2 a"),
            By.cssSelector("h2.a-size-mini a"));

    public AmazonResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void applyFourStarsAndAboveFilter() {
        WebElement filter = findFirstClickableFilter();
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", filter);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", filter);
        findFirstProductLink();
    }

    public void clickFirstProduct() {
        WebElement firstProduct = findFirstProductLink();
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", firstProduct);
        firstProduct.sendKeys(Keys.chord(Keys.COMMAND, Keys.ENTER));
    }

    private WebElement findFirstClickableFilter() {
        for (By locator : fourStarsFilterLocators) {
            try {
                return wait.until(ExpectedConditions.elementToBeClickable(locator));
            } catch (Exception ignored) {
                // Try the next known filter locator.
            }
        }
        throw new NoSuchElementException("Could not find a clickable '4 stars & above' filter.");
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
}
