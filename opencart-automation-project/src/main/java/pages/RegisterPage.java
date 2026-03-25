package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    private WebDriver driver;

    private By firstNameField = By.id("input-firstname");
    private By lastNameField = By.id("input-lastname");
    private By emailField = By.id("input-email");
    private By telephoneField = By.id("input-telephone");
    private By passwordField = By.id("input-password");
    private By confirmPasswordField = By.id("input-confirm");
    private By privacyPolicyCheckbox = By.name("agree");
    private By continueButton = By.cssSelector("input.btn-primary");
    private By successMessage = By.cssSelector(".alert-success");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void registerUser(String firstName, String lastName, String email, String phone, String password) {
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(telephoneField).sendKeys(phone);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(confirmPasswordField).sendKeys(password);
        driver.findElement(privacyPolicyCheckbox).click();
        driver.findElement(continueButton).click();
    }

    public boolean isSuccessMessageDisplayed() {
        return !driver.findElements(successMessage).isEmpty();
    }
}