package com.prime.selenium.tests;

import com.prime.selenium.base.DriverFactory;
import com.prime.selenium.pages.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class AmazonAddToCartTest {

    @Test
    public void addMonitorAndVerifyCheckoutRedirectsToLogin() {

        WebDriver driver = DriverFactory.getDriver();

        HomePage home = new HomePage(driver);
        SearchResultsPage results = new SearchResultsPage(driver);
        ProductPage product = new ProductPage(driver);
        LoginPage login = new LoginPage(driver);

        home.open();
        home.searchProduct("computer monitor");
        results.selectFirstProduct();
        product.addToCart();
        product.proceedToCheckout();

        Assert.assertTrue(
                login.isLoginPageDisplayed(),
                "Login page should be displayed after proceeding to checkout"
        );
        
        login.enterMobileNumber(System.getenv("AMAZON_MOBILE"));
        login.clickContinue();
        login.enterPassword(System.getenv("AMAZON_PASSWORD"));
        login.signIn();
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
