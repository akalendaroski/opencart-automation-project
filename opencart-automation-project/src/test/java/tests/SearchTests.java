package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.HomePage;
import com.automation.pages.SearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTests extends BaseTest {

    @Test(groups = "smoke")
    public void testSearchValidProduct() {
        HomePage homePage = new HomePage(driver);
        homePage.searchProduct("MacBook");

        SearchPage searchPage = new SearchPage(driver);
        Assert.assertTrue(searchPage.getSearchResultsCount() > 0, "Search results should be > 0");
    }

    @Test(groups = "regression")
    public void testSearchInvalidProduct() {
        HomePage homePage = new HomePage(driver);
        homePage.searchProduct("XYZ12345");

        SearchPage searchPage = new SearchPage(driver);
        Assert.assertTrue(searchPage.isNoResultsMessageDisplayed(), "No results message should be displayed");
    }

    @Test(groups = "regression")
    public void testSearchEmptyQuery() {
        HomePage homePage = new HomePage(driver);
        homePage.searchProduct("");

        SearchPage searchPage = new SearchPage(driver);
        // Може да провериш дали се прикажува сите продукти или специјална порака
    }
}