package com.qa.automation.enums;

import java.util.Locale;

public enum BrowserType {
    CHROME,
    SAFARI;

    public static BrowserType from(String browser) {
        if (browser == null || browser.isBlank()) {
            return CHROME;
        }
        return BrowserType.valueOf(browser.trim().toUpperCase(Locale.ROOT));
    }
}
