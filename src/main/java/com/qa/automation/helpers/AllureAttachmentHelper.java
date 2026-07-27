package com.qa.automation.helpers;

import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public final class AllureAttachmentHelper {
    private AllureAttachmentHelper() {
    }

    @Attachment(value = "{attachmentName}", type = "image/png")
    public static byte[] attachScreenshot(String attachmentName, WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}