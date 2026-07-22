package com.qa.automation.pages;

import com.qa.automation.driver.DriverManager;
import com.qa.automation.helpers.WaitHelper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WaitHelper waitHelper;

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.waitHelper = new WaitHelper(driver);
        PageFactory.initElements(driver, this);
    }

    protected void click(WebElement element) {
        waitHelper.clickable(element).click();
    }

    protected void type(WebElement element, String value) {
        waitHelper.visible(element);
        element.clear();
        element.sendKeys(value);
    }

    protected String text(WebElement element) {
        return waitHelper.visible(element).getText();
    }
}
