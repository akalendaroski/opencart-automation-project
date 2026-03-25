package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.CartPage;
import com.automation.pages.HomePage;
import com.automation.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {

    @Test(groups = "smoke")
    public void testAddToCart() {
        HomePage homePage = new HomePage(driver);
        homePage.searchProduct("MacBook");

        ProductPage productPage = new ProductPage(driver);
        productPage.clickProductByIndex(0); // Кликни на првиот производ
        productPage.addToCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(productPage.isSuccessMessageDisplayed(), "Product should be added to cart!");
    }

    @Test(groups = "regression")
    public void testRemoveFromCart() {
        HomePage homePage = new HomePage(driver);
        homePage.searchProduct("MacBook");

        ProductPage productPage = new ProductPage(driver);
        productPage.clickProductByIndex(0);
        productPage.addToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.removeItemByIndex(0);

        Assert.assertEquals(cartPage.getCartItemsCount(), 0, "Cart should be empty after removing the item!");
    }
}