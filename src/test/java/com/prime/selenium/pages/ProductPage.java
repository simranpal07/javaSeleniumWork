package com.prime.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class ProductPage {

    private WebDriverWait wait;

    private By addToCartBtn = By.id("add-to-cart-button");
    private By proceedToCheckoutBtn = By.name("proceedToRetailCheckout");

    public ProductPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void addToCart() {
        wait.until(ExpectedConditions
                .elementToBeClickable(addToCartBtn))
                .click();
    }

    public void proceedToCheckout() {
        wait.until(ExpectedConditions
                .elementToBeClickable(proceedToCheckoutBtn))
                .click();
    }
}
