package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
    private WebDriver driver;

    private By addToCartButton = By.id("button-cart");
    private By successMessage = By.cssSelector(".alert-success");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addToCart() {
        driver.findElement(addToCartButton).click();
    }

    public boolean isSuccessMessageDisplayed() {
        return !driver.findElements(successMessage).isEmpty();
    }
}