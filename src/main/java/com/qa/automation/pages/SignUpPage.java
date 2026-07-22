package com.qa.automation.pages;

import com.qa.automation.config.Configurations;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@SuppressWarnings("unused")
public class SignUpPage extends BasePage {
    @FindBy(css = "[data-testid='signup-name-input']")
    private WebElement nameInput;

    @FindBy(css = "[data-testid='signup-email-input']")
    private WebElement emailInput;

    @FindBy(css = "[data-testid='signup-password-input']")
    private WebElement passwordInput;

    @FindBy(css = "[data-testid='signup-button']")
    private WebElement signUpButton;

    @FindBy(css = "[data-testid='signup-message']")
    private WebElement signUpMessage;

    public SignUpPage open() {
        driver.get(Configurations.uiBaseUrl() + "/#/signup");
        return this;
    }

    public SignUpPage signUpExpectingMessage(String name, String email, String password) {
        type(nameInput, name);
        type(emailInput, email);
        type(passwordInput, password);
        click(signUpButton);
        return this;
    }

    public String message() {
        return text(signUpMessage);
    }
}
