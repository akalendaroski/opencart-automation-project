package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.HomePage;
import com.automation.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class RegistrationTests extends BaseTest {

    @DataProvider(name = "validUsers")
    public Object[][] validUsers() {
        return new Object[][]{
                {"Ana", "Mirchevska", "ana" + System.currentTimeMillis() + "@mail.com", "071123456", "Password123"},
                {"Marko", "Petkov", "marko" + System.currentTimeMillis() + "@mail.com", "071654321", "Password123"}
        };
    }

    @Test(dataProvider = "validUsers", groups = "smoke")
    public void testSuccessfulRegistration(String firstName, String lastName, String email, String phone, String password) {
        HomePage homePage = new HomePage(driver);
        homePage.navigateToRegister();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.registerUser(firstName, lastName, email, phone, password);

        Assert.assertTrue(registerPage.isSuccessMessageDisplayed(), "Success message should be displayed!");
    }

    @DataProvider(name = "existingUser")
    public Object[][] existingUser() {
        return new Object[][]{
                {"Ana", "Mirchevska", "existinguser@mail.com", "071111111", "Password123"}
        };
    }

    @Test(dataProvider = "existingUser", groups = "regression")
    public void testRegistrationWithExistingEmail(String firstName, String lastName, String email, String phone, String password) {
        HomePage homePage = new HomePage(driver);
        homePage.navigateToRegister();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.registerUser(firstName, lastName, email, phone, password);

        // Тука можеш да провериш дали е прикажана грешка за постоечки e-mail
        Assert.assertFalse(registerPage.isSuccessMessageDisplayed(), "Success message should NOT be displayed!");
    }
}