package com.example.selenium.support;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Central place to create a Chrome WebDriver with sensible defaults for learning projects.
 */
public final class WebDriverFactory {

    private WebDriverFactory() {
    }

    public static WebDriver createChrome() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("selenium.headless", "false"))) {
            options.addArguments("--headless=new", "--window-size=1280,900");
        }
        options.addArguments("--disable-search-engine-choice-screen");
        return new ChromeDriver(options);
    }
}
