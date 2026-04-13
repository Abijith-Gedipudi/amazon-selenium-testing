package com.example.selenium;

import com.example.selenium.support.WebDriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Minimal test with almost no page-specific logic — good first run to verify setup.
 */
class ExampleComTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = WebDriverFactory.createChrome();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void pageTitleContainsExample() {
        driver.get("https://example.com/");
        wait.until(ExpectedConditions.titleContains("Example"));
        assertTrue(driver.getTitle().contains("Example"));
    }

    @Test
    void bodyHasVisibleContent() {
        driver.get("https://example.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
        assertTrue(driver.findElement(By.tagName("body")).getText().length() > 0);
    }
}
