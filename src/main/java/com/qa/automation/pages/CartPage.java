package com.qa.automation.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

@SuppressWarnings({"unused", "MismatchedQueryAndUpdateOfCollection"})
public class CartPage extends BasePage {
    @FindBy(css = "[data-testid='cart-item']")
    private List<WebElement> cartItems;

    @FindBy(css = "[data-testid='cart-total']")
    private WebElement cartTotal;

    @FindBy(css = "[data-testid='checkout-button']")
    private WebElement checkoutButton;

    public int itemCount() {
        return cartItems.size();
    }

    public String total() {
        return text(cartTotal);
    }

    public boolean isCheckoutEnabled() {
        return checkoutButton.isEnabled();
    }
}
