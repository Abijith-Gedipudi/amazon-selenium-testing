package com.example.selenium;

import com.example.selenium.support.WebDriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * End-to-end smoke test against Saucedemo (intentionally simple UI for practice).
 * Demo credentials are published on the site; do not use real passwords here.
 */
class SauceDemoSmokeTest {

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
    void loginAndSeeInventory() {
        driver.get("https://www.saucedemo.com/");

        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        username.sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebElement inventory = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));
        Assert.assertTrue(inventory.isDisplayed(), "Inventory should load after login");
    }
}
