package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;

    private By searchBox = By.name("search");
    private By searchButton = By.cssSelector("button.btn-default");
    private By myAccountLink = By.linkText("My Account");
    private By registerLink = By.linkText("Register");
    private By loginLink = By.linkText("Login");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchProduct(String productName) {
        driver.findElement(searchBox).sendKeys(productName);
        driver.findElement(searchButton).click();
    }

    public void clickMyAccount() {
        driver.findElement(myAccountLink).click();
    }

    public void navigateToRegister() {
        driver.findElement(registerLink).click();
    }

    public void navigateToLogin() {
        driver.findElement(loginLink).click();
    }
}