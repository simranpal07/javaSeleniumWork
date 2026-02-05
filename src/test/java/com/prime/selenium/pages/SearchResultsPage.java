package com.prime.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class SearchResultsPage {

    private WebDriverWait wait;

    private By firstProduct =
        By.cssSelector("div[data-component-type='s-search-result']  a h2");

    public SearchResultsPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void selectFirstProduct() {
        wait.until(ExpectedConditions
                .visibilityOfElementLocated(firstProduct))
                .click();
    }
}
