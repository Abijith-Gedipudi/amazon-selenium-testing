package com.example.selenium;

import com.example.selenium.support.WebDriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * Minimal test with almost no page-specific logic — good first run to verify setup.
 */
class ExampleComTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    void setUp() {
        driver = WebDriverFactory.createChrome();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterMethod
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void pageTitleContainsExample() {
        driver.get("https://example.com/");
        wait.until(ExpectedConditions.titleContains("Example"));
        Assert.assertTrue(driver.getTitle().contains("Example"));
    }

    @Test
    void bodyHasVisibleContent() {
        driver.get("https://example.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().length() > 0);
    }
}
