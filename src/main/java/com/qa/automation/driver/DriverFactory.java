package com.qa.automation.driver;

import com.qa.automation.config.Configurations;
import com.qa.automation.enums.BrowserType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariDriver;

import java.nio.file.Path;

public final class DriverFactory {
    private DriverFactory() {
    }

    public static WebDriver createDriver() {
        BrowserType browser = BrowserType.from(Configurations.browser());
        return switch (browser) {
            case CHROME -> createChromeDriver();
            case SAFARI -> createSafariDriver();
        };
    }

    private static WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        if (Configurations.headless()) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1440,1000");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--user-data-dir=" + chromeProfilePath());
        return new ChromeDriver(options);
    }

    private static WebDriver createSafariDriver() {
        return new SafariDriver();
    }

    private static String chromeProfilePath() {
        return Path.of(
                "target",
                "chrome-profiles",
                "thread-" + Thread.currentThread().getId()
        ).toAbsolutePath().toString();
    }
}
