package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.HomePage;
import com.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @DataProvider(name = "validLogin")
    public Object[][] validLogin() {
        return new Object[][]{
                {"existinguser@mail.com", "Password123"}
        };
    }

    @Test(dataProvider = "validLogin", groups = "smoke")
    public void testValidLogin(String email, String password) {
        HomePage homePage = new HomePage(driver);
        homePage.navigateToLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        Assert.assertTrue(driver.getTitle().contains("My Account"), "Login should navigate to My Account page!");
    }

    @Test(groups = "regression")
    public void testInvalidEmail() {
        HomePage homePage = new HomePage(driver);
        homePage.navigateToLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrongemail@mail.com", "Password123");

        // Тука можеш да додадеш assert за прикажана грешка
    }

    @Test(groups = "regression")
    public void testInvalidPassword() {
        HomePage homePage = new HomePage(driver);
        homePage.navigateToLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("existinguser@mail.com", "WrongPassword");

        // Тука можеш да додадеш assert за прикажана грешка
    }
}