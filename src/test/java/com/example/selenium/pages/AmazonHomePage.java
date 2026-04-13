package com.example.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AmazonHomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchBox = By.cssSelector("input#twotabsearchtextbox");
    private final By searchButton = By.cssSelector("input#nav-search-submit-button");

    public AmazonHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get("https://www.amazon.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
    }

    public void searchFor(String text) {
        WebElement box = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        box.clear();
        box.sendKeys(text);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }
}
