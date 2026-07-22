package com.qa.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

@SuppressWarnings({"unused", "MismatchedQueryAndUpdateOfCollection"})
public class ProductsPage extends BasePage {
    private static final By PRODUCT_CARD = By.cssSelector("[data-testid='product-card']");

    @FindBy(css = "[data-testid='products-grid']")
    private WebElement productsGrid;

    @FindBy(css = "[data-testid='product-card']")
    private List<WebElement> productCards;

    @FindBy(css = "[data-testid='product-search']")
    private WebElement productSearch;

    @FindBy(css = "[data-testid='add-to-cart-1']")
    private WebElement firstProductAddButton;

    @FindBy(css = "[data-testid='nav-cart']")
    private WebElement navCart;

    public ProductsPage waitUntilLoaded() {
        text(productsGrid);
        waitHelper.waitForNumberOfElementsToBeMoreThan(PRODUCT_CARD, 0);
        return this;
    }

    public int productCount() {
        waitUntilLoaded();
        return productCards.size();
    }

    public ProductsPage search(String value) {
        type(productSearch, value);
        return this;
    }

    public ProductsPage addFirstProductToCart() {
        click(firstProductAddButton);
        return this;
    }

    public CartPage openCart() {
        click(navCart);
        return new CartPage();
    }
}
