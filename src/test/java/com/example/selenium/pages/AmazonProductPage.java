package com.example.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AmazonProductPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By title = By.cssSelector("#productTitle");
    private final By priceWhole = By.cssSelector("span.a-price-whole");
    private final By priceFraction = By.cssSelector("span.a-price-fraction");

    public AmazonProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public String getProductTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText().trim();
    }

    public String getProductPrice() {
        String whole = wait.until(ExpectedConditions.visibilityOfElementLocated(priceWhole)).getText().trim();
        String fraction = wait.until(ExpectedConditions.visibilityOfElementLocated(priceFraction)).getText().trim();
        return whole + "." + fraction;
    }
}
