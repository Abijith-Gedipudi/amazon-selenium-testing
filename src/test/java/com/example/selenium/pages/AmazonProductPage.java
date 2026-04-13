package com.example.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AmazonProductPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By title = By.cssSelector("#productTitle");
    private final List<By> priceLocators = List.of(
            By.cssSelector("span.a-price.aok-align-center span.a-offscreen"),
            By.cssSelector("span.a-price span.a-offscreen"),
            By.cssSelector("#corePrice_feature_div span.a-offscreen"),
            By.cssSelector("#priceblock_ourprice"),
            By.cssSelector("#priceblock_dealprice"));

    public AmazonProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public String getProductTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText().trim();
    }

    public String getProductPrice() {
        for (By locator : priceLocators) {
            try {
                WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                String rawPrice = priceElement.getText().trim();
                if (!rawPrice.isEmpty()) {
                    return rawPrice;
                }
            } catch (Exception ignored) {
                // Try the next known locator.
            }
        }
        throw new NoSuchElementException("Could not locate product price on product details page.");
    }
}
