package com.qa.automation.pages;

import com.qa.automation.config.Configurations;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@SuppressWarnings("unused")
public class LoginPage extends BasePage {
    @FindBy(css = "[data-testid='username-input']")
    private WebElement usernameInput;

    @FindBy(css = "[data-testid='password-input']")
    private WebElement passwordInput;

    @FindBy(css = "[data-testid='login-button']")
    private WebElement loginButton;

    @FindBy(css = "[data-testid='login-message']")
    private WebElement loginMessage;

    public LoginPage open() {
        driver.get(Configurations.uiBaseUrl() + "/#/login");
        return this;
    }

    public ProductsPage loginAs(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
        return new ProductsPage();
    }

    public LoginPage loginExpectingError(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
        return this;
    }

    public String errorMessage() {
        return text(loginMessage);
    }
}
