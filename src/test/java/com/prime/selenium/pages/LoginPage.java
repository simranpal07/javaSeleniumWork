package com.prime.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.WebElement;

public class LoginPage {

    private WebDriverWait wait;

    private By emailPhoneField = By.id("ap_email_login");
    private By continueButton = By.id("continue");
    private By passwordField = By.id("ap_password");
    private By signInButton = By.id("signInSubmit");
    private By secureCheckout = By.id("nav-checkout-title-header-text");

    public LoginPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isLoginPageDisplayed() {
        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(emailPhoneField))
                .isDisplayed();
    }
    
    public void enterMobileNumber(String emailOrPhone) {
        WebElement emailField = wait.until(
                ExpectedConditions.elementToBeClickable(emailPhoneField));
        emailField.clear();
        emailField.sendKeys(emailOrPhone);
    }
    
    public void clickContinue() {
        WebElement continueBtn = wait.until(
                ExpectedConditions.elementToBeClickable(continueButton));
        continueBtn.click();
    }
    
    public void enterPassword(String password) {
    	WebElement emailField = wait.until(
                ExpectedConditions.elementToBeClickable(passwordField));
        emailField.clear();
        emailField.sendKeys(password);
    }
    
    public void signIn() {
        WebElement signInBtn = wait.until(
                ExpectedConditions.elementToBeClickable(signInButton));
        signInBtn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(secureCheckout));
    }
}
