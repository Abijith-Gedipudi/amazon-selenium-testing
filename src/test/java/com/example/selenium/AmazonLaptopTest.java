package com.example.selenium;

import com.example.selenium.pages.AmazonHomePage;
import com.example.selenium.pages.AmazonProductPage;
import com.example.selenium.pages.AmazonResultsPage;
import com.example.selenium.support.WebDriverFactory;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

public class AmazonLaptopTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.createChrome();
        driver.manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(description = "Search laptop, apply 4-star filter, open first product and validate details")
    public void verifyLaptopTitleAndPriceFromFirstFilteredResult() {
        try {
            AmazonHomePage homePage = new AmazonHomePage(driver);
            AmazonResultsPage resultsPage = new AmazonResultsPage(driver);

            homePage.open();
            homePage.searchFor("laptop");
            resultsPage.applyFourStarsAndAboveFilter();

            String parentWindow = driver.getWindowHandle();
            resultsPage.clickFirstProduct();
            switchToNewTab(parentWindow);

            AmazonProductPage productPage = new AmazonProductPage(driver);
            String title = productPage.getProductTitle();
            String price = productPage.getProductPrice();

            System.out.println("Product title: " + title);
            System.out.println("Product price: " + price);

            Assert.assertTrue(title.toLowerCase().contains("laptop"),
                    "Expected product title to contain 'laptop' but was: " + title);
        } catch (TimeoutException timeoutException) {
            Assert.fail("Timed out while waiting for Amazon elements. Locator/page might have changed.", timeoutException);
        } catch (Exception exception) {
            Assert.fail("Unexpected error in Amazon test flow.", exception);
        }
    }

    private void switchToNewTab(String parentWindow) {
        WebDriverWait tabWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        tabWait.until(webDriver -> webDriver.getWindowHandles().size() > 1);
        Set<String> allWindows = driver.getWindowHandles();
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(parentWindow)) {
                driver.switchTo().window(windowHandle);
                return;
            }
        }
        throw new IllegalStateException("New tab did not open after clicking the first product.");
    }
}
